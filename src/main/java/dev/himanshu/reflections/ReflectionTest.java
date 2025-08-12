package dev.himanshu.reflections;

import java.lang.reflect.*;

public class ReflectionTest {

    public static void main(String[] args) throws InstantiationException, IllegalAccessException, ClassNotFoundException, NoSuchMethodException, InvocationTargetException, NoSuchFieldException {
//        reflectionOnMethods();
//        reflectionOnFields();
        reflectionOnConstructor();
    }

    private static void reflectionOnConstructor() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {

        // Creating Object using getInstance() method
        System.out.println(Singleton.getInstance().hashCode());

        Class<Singleton> clazz = Singleton.class;
        Constructor<Singleton> declaredConstructor = clazz.getDeclaredConstructor();
        declaredConstructor.setAccessible(true); // Making private constructor to accessible

        // Creating Object by calling Constructor
        declaredConstructor.newInstance();
        System.out.println(clazz.getName().hashCode());

        /*
        * Testing for enum Singleton
        * */

        /*
        System.out.println(SingletonEnum.INSTANCE.hashCode());

        Class<SingletonEnum> clazzz = SingletonEnum.class;
        Constructor<SingletonEnum> declaredConstructors = clazzz.getDeclaredConstructor();  // We will get error at this line itself
        declaredConstructors.setAccessible(true);
        declaredConstructors.newInstance();
        System.out.println(clazzz.getName().hashCode());
        */
    }

    private static void reflectionOnFields() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchFieldException {

        Class<?> clazz = Eagle.class;

//        Field[] fields = clazz.getFields();
//        for(Field field : fields){
//            System.out.println("Field Name: "+ field.getName());
//            System.out.println("Field Modifier: "+ Modifier.toString(field.getModifiers()));
//            System.out.println("Field Type: "+ field.getType());
//            System.out.println("*********************");
//        }

//        Field[] allFields = clazz.getDeclaredFields();
//        for(Field field : allFields){
//            System.out.println("Field Name: "+ field.getName());
//            System.out.println("Field Modifier: "+ Modifier.toString(field.getModifiers()));
//            System.out.println("Field Type: "+ field.getType());
//            System.out.println("*********************");
//        }

        Eagle eagle = (Eagle) clazz.getDeclaredConstructor().newInstance();
        Field canSwim = clazz.getDeclaredField("canSwim");
        canSwim.set(eagle, true);
        System.out.println(eagle.canSwim);

        Field breed = clazz.getDeclaredField("breed");
        breed.setAccessible(true);
        breed.set(eagle, "Breed1");
        System.out.println(eagle.getBreed());
    }

    private static void reflectionOnMethods() throws InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchMethodException {

        Class<Eagle> clazz = Eagle.class;

//        System.out.println(clazz.getName());
//        System.out.println(Modifier.toString(clazz.getModifiers()));
//        System.out.println("*********************");
//        Method[] methods = clazz.getMethods(); // Returns only public methods from this class and super class
//        for(Method method:methods){
//            System.out.println("Method Name: "+ method.getName());
//            System.out.println("Return Type: "+ method.getReturnType());
//            System.out.println("Class Name: "+ method.getDeclaringClass());
//            System.out.println("*********************");
//        }

        Method[] allMethods = clazz.getDeclaredMethods(); // Returns all methods from this class only
        for(Method method:allMethods){
            System.out.println("Method Name: "+ method.getName());
            System.out.println("Return Type: "+ method.getReturnType());
            System.out.println("Class Name: "+ method.getDeclaringClass());
            System.out.println("*********************");
        }

//        Object eagle = clazz.newInstance();

        Object eagle = clazz.getDeclaredConstructor().newInstance();
        Method method = clazz.getMethod("fly", int.class, boolean.class, String.class);
        method.invoke(eagle, 1, true, "Sky");
    }

}
