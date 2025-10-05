package model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

public abstract class ObjectPlus implements Serializable {
    private static Map<Class, List<ObjectPlus>> extentsMap = new Hashtable<>();

    public ObjectPlus(){
        List extent = null;
        Class thisClass = this.getClass();

        if(Character.class.isAssignableFrom(thisClass)){
            if(extentsMap.containsKey(Character.class)){
                extent = extentsMap.get(Character.class);
            }
            else{
                extent = new ArrayList();
                extentsMap.put(Character.class, extent);
            }
            extent.add(this);
        }

        if(extentsMap.containsKey(thisClass)){
            extent = extentsMap.get(thisClass);
        }
        else
        {
            extent = new ArrayList();
            extentsMap.put(thisClass, extent);
        }
        extent.add(this);
    }

    public static void writeExtents(ObjectOutputStream stream) throws IOException {
        stream.writeObject(extentsMap);
    }

    public static void readExtents(ObjectInputStream stream) throws IOException, ClassNotFoundException {
        extentsMap = (Hashtable) stream.readObject();
    }

    public static void deleteObjectFromExtent(ObjectPlus objectPlus){
        List extent = null;
        if(extentsMap.containsKey(objectPlus.getClass())){
            extent = extentsMap.get(objectPlus.getClass());
        }
        else throw new IllegalArgumentException("Extent not found");
        extent.remove(objectPlus);
    }

    public static void showExtent(Class thisClass) throws Exception{
        List extent = null;
        if(extentsMap.containsKey(thisClass)){
            extent = extentsMap.get(thisClass);
        }
        else
        {
            throw new Exception("Unable to find extent for class " + thisClass);
        }
        System.out.println("Extent of class: " + thisClass.getSimpleName());
        if(Character.class.isAssignableFrom(thisClass)){
            extent.sort((firstCharacter, secondCharacter) -> {
                if(firstCharacter == secondCharacter) return 0;
                int tmp = Integer.compare(((Character) firstCharacter).getLevel(), (((Character) secondCharacter).getLevel()));
                if(tmp != 0){
                    if(tmp == 1)
                        return -1;
                    if (tmp == -1)
                        return 1;
                }
                return ((Character) firstCharacter).getName().compareTo(((Character) secondCharacter).getName());
            });
        }

        for(Object o: extent){
            System.out.println(o);
        }
    }
    public static boolean checkIfExtentExists(Class classType){
        return extentsMap.containsKey(classType);
    }
    public static ArrayList<ObjectPlus> getExtent(Class classType) throws ClassNotFoundException{
        if(extentsMap.containsKey(classType)){
            List extent = new ArrayList<>(extentsMap.get(classType));
            if(Character.class.isAssignableFrom(classType)){
                extent.sort((firstCharacter, secondCharacter) -> {
                    if(firstCharacter == secondCharacter) return 0;
                    int tmp = Integer.compare(((Character) firstCharacter).getLevel(), (((Character) secondCharacter).getLevel()));
                    if(tmp != 0){
                        if(tmp == 1)
                            return -1;
                        if (tmp == -1)
                            return 1;
                    }
                    return ((Character) firstCharacter).getName().compareTo(((Character) secondCharacter).getName());
                });
            }
            return new ArrayList<ObjectPlus>(extent);
        }

        throw new ClassNotFoundException(classType.toString() + " not found. Stored extents: " + extentsMap.keySet());
    }
}
