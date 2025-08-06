/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nhk.repositories.impl;

import com.nhk.pojo.Product;
import com.nhk.tkw_b2.tkwUtils;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;

/**
 *
 * @author admin
 */
public class ProductRepositoryImpl {
    public List<Product> getProducts(Map<String, String> params) {
        try (Session s = tkwUtils.getFACTORY().openSession()){
            CriteriaBuilder b = s.getCriteriaBuilder();
            CriteriaQuery<Product> query = b.createQuery(Product.class); //select * FROM product
            Root root = query.from(Product.class);
            query.select(root);
            
            if (params != null) {
                String kw = params.get("kw");
                if(kw != null && !kw.isEmpty())
                    query.where(b.like(root.get("name"), String.format("%%%s%%", kw))); //select * FROM product where name LIKE "kw"
            }
            
            String fromPrice = params.get("fromPrice");
            
            Query q = s.createQuery(query); //q lưu hoàn thiện query select * FROM product where name LIKE "kw"
            return q.getResultList(); //chạy query
        }
    }
}
