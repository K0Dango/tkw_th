/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.nhk.tkw_b2;

import com.nhk.repositories.impl.CategoryRepositoryImpl;
import com.nhk.repositories.impl.ProductRepositoryImpl;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 */
public class Tkw_b2 {

    public static void main(String[] args) {
//        CategoryRepositoryImpl s = new CategoryRepositoryImpl();
//        s.getCates().forEach(c-> System.out.println(c.getName()));
        
        ProductRepositoryImpl s = new ProductRepositoryImpl();
        Map<String, String> params = new HashMap<>();
        params.put("kw", "galaxy");        
        s.getProducts(params).forEach(p -> System.out.println(p.getName()));
        
    }
}
