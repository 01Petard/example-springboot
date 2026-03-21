package com.example.util;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;

/**
 * 处理复杂对象的深拷贝
 * @author zexiao.huang
 * @since 2025-07-17 11:14:53
 */
public class DeepCopyUtils {

    /**
     * 使用序列化方式进行深拷贝（需要对象实现 Serializable）
     */
    public static <T extends Serializable> T deepCopy(T object) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(object);
            oos.close();

            ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
            ObjectInputStream ois = new ObjectInputStream(bais);
            T copy = (T) ois.readObject();
            ois.close();

            return copy;
        } catch (Exception e) {
            throw new RuntimeException("深拷贝失败", e);
        }
    }

    /**
     * 使用 JSON 序列化方式进行深拷贝
     */
    public static <T> T deepCopyByJson(T object, Class<T> clazz) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(object);
            return mapper.readValue(json, clazz);
        } catch (Exception e) {
            throw new RuntimeException("JSON深拷贝失败", e);
        }
    }
}
