package ru.aston;

public class Main {
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("один", 1);
        map.put("два", 2);
        map.put("три", 3);
        System.out.println("Размер после трёх put: " + map.size());

        System.out.println("get(\"два\")= " + map.get("два"));
        System.out.println("get(\"нет такого\") = " + map.get("нет такого"));

        Integer oldValue = map.put("два", 22);
        System.out.println("put(\"два\", 22) вернул старое: " + oldValue);
        System.out.println("get(\"два\") теперь: " + map.get("два"));

        Integer removed = map.remove("один");
        System.out.println("remove(\"один\") вернул: " + removed);
        System.out.println("Размер после remove:    " + map.size());

        System.out.println("remove(\"нет такого\") = " + map.remove("нет такого"));

        for (int i = 0; i < 100; i++) {
            map.put("ключ_" + i, i);
        }
        System.out.println("Размер после массовой вставки: " + map.size());

        System.out.println("get(\"ключ_0\")   = " + map.get("ключ_0"));
        System.out.println("get(\"ключ_50\")  = " + map.get("ключ_50"));
        System.out.println("get(\"ключ_99\")  = " + map.get("ключ_99"));
        System.out.println("get(\"три\")      = " + map.get("три"));
    }
}
