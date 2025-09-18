/*
 * Copyright (C) 2015 cesarvefe
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package edu.unisabana.dyas.samples.services.client;



import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import edu.unisabana.dyas.sampleprj.dao.mybatis.mappers.ClienteMapper;
import edu.unisabana.dyas.sampleprj.dao.mybatis.mappers.ItemMapper;
import edu.unisabana.dyas.samples.entities.Cliente;
import edu.unisabana.dyas.samples.entities.Item;

/**
 *
 * @author cesarvefe
 */
public class MyBatisExample {

    /**
     * Método que construye una fábrica de sesiones de MyBatis a partir del
     * archivo de configuración ubicado en src/main/resources
     *
     * @return instancia de SQLSessionFactory
     */
    public static SqlSessionFactory getSqlSessionFactory() {
        SqlSessionFactory sqlSessionFactory = null;
        if (sqlSessionFactory == null) {
            InputStream inputStream;
            try {
                inputStream = Resources.getResourceAsStream("mybatis-config.xml");
                sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
            } catch (IOException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return sqlSessionFactory;
    }

    /**
     * Programa principal de ejempo de uso de MyBATIS
     * @param args
     * @throws SQLException 
     */
public static void main(String args[]) throws SQLException {
    SqlSessionFactory sessionfact = getSqlSessionFactory();
    
    try (SqlSession sqlss = sessionfact.openSession()) {
        // Obtener mappers
        ClienteMapper cm = sqlss.getMapper(ClienteMapper.class);
        ItemMapper im = sqlss.getMapper(ItemMapper.class);
        
        // Consultar todos los clientes
        List<Cliente> clientes = cm.consultarClientes();
        System.out.println("Clientes encontrados: " + clientes.size());
        for (Cliente cliente : clientes) {
            System.out.println("Cliente: " + cliente.getNombre());
        }
        
        // Consultar items
        List<Item> items = im.consultarItems();
        System.out.println("Items encontrados: " + items.size());
        
        // Intentar consultar un cliente específico (si existe)
        try {
            Cliente cliente = cm.consultarCliente(123456789);
            if (cliente != null) {
                System.out.println("Cliente específico: " + cliente.getNombre());
            } else {
                System.out.println("Cliente con documento 123456789 no encontrado");
            }
        } catch (Exception e) {
            System.out.println("Error consultando cliente: " + e.getMessage());
        }
        
        sqlss.commit();
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

}
