package servicio;

import modelo.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    private ArrayList<MaterialBibliografico> inventario;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
        this.inventario = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamos = new ArrayList<>();
        // Inicializar con algunos datos de ejemplo
        inventario.add(new Libro(1, "El Quijote", "Cervantes", "123456"));
        inventario.add(new Libro(2, "1984", "Orwell", "789012"));
        usuarios.add(new Usuario(1, "Juan Pérez"));
        usuarios.add(new Usuario(2, "María López"));
    }

    public void mostrarInventario() {
        System.out.println("Inventario de Material Bibliográfico:");
        for (MaterialBibliografico mat : inventario) {
            System.out.println(mat);
        }
    }

    public void realizarPrestamo(Scanner scanner) {
        System.out.print("Ingrese ID del usuario: ");
        int idUsuario = scanner.nextInt();
        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.print("Ingrese ID del material: ");
        int idMaterial = scanner.nextInt();
        MaterialBibliografico material = buscarMaterial(idMaterial);
        if (material == null || !material.isDisponible()) {
            System.out.println("Material no encontrado o no disponible.");
            return;
        }

        Prestamo prestamo = new Prestamo(usuario, material);
        prestamos.add(prestamo);
        usuario.agregarPrestamo(prestamo);
        material.setDisponible(false);
        System.out.println("Préstamo realizado exitosamente.");
    }

    public void realizarDevolucion(Scanner scanner) {
        System.out.print("Ingrese ID del usuario: ");
        int idUsuario = scanner.nextInt();
        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.println("Préstamos pendientes del usuario:");
        for (Prestamo p : usuario.getPrestamos()) {
            if (p.getFechaDevolucionReal() == null) {
                System.out.println(p);
            }
        }

        System.out.print("Ingrese ID del material a devolver: ");
        int idMaterial = scanner.nextInt();
        for (Prestamo p : prestamos) {
            if (p.getUsuario().getId() == idUsuario && p.getMaterial().getId() == idMaterial && p.getFechaDevolucionReal() == null) {
                p.devolver();
                System.out.println("Devolución realizada. Multa: " + p.getMulta());
                return;
            }
        }
        System.out.println("Préstamo no encontrado.");
    }

    public void mostrarMultas() {
        System.out.println("Multas pendientes:");
        for (Prestamo p : prestamos) {
            if (p.getMulta() > 0) {
                System.out.println(p);
            }
        }
    }

    private Usuario buscarUsuario(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    private MaterialBibliografico buscarMaterial(int id) {
        for (MaterialBibliografico m : inventario) {
            if (m.getId() == id) return m;
        }
        return null;
    }
}