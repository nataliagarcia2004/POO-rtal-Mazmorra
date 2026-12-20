package mazmorra;

import java.io.*;

public class prueba1 {

    private static void comprobar(boolean condicion, String mensaje) {

        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }

    public static void main(String[] args) throws Exception {

        // 1. ATRIBUTOS INICIALES

        Personaje p = new Personaje(
                "Callan", 10, 10, 2, 1, 1, 5, 5);

        comprobar(p.estaVivo()
                && p.getSalud() == 10
                && p.getSaludMax() == 10
                && p.getAccionesRestantes() == 2
                && p.getEnergia() == 5
                && p.getMana() == 5, "Estado inicial");

        comprobar(p.getFuerza() == 2
                && p.getDestreza() == 1
                && p.getHabilidadMagica() == 1
                && p.getProteccion() == 0,
                "Atributos iniciales");


        // 2. OBJETOS E INVENTARIO

        Reliquia r = new Reliquia("Reliquia");

        Armadura a = new Armadura("Coraza", 2);

        ArmaduraMagica am = new ArmaduraMagica(
                "Cota Arcana", 2, 1, 0, 1);

        Municion f = new Municion(
                "Flechas", TipoMunicion.FLECHAS, 5);

        Municion vacia = new Municion(
                "Vacias", TipoMunicion.FLECHAS, 0);

        Municion pi = new Municion(
                "Piedras", TipoMunicion.PIEDRAS, 2);

        Municion pe = new Municion(
                "Perdigones", TipoMunicion.PERDIGONES, 3);

        comprobar(!p.tieneReliquia()
                && p.calcularPuntuacion() == 0,
                "Inventario vacio");

        comprobar(r.getValorOro() == 100
                && a.getValorOro() == 2
                && am.getValorOro() == 2
                && f.getValorOro() == 5,
                "Valor de objetos");

        comprobar(p.agregarObjeto(a)
                && p.agregarObjeto(am)
                && p.agregarObjeto(vacia)
                && p.agregarObjeto(f)
                && p.agregarObjeto(pi)
                && p.agregarObjeto(pe),
                "Agregar objetos");

        comprobar(!p.agregarObjeto(a)
                && !p.agregarObjeto(null),
                "Duplicados y nulos");

        p.getInventario().clear();

        comprobar(p.getInventario().size() == 6,
                "Copia inventario");


        // 3. MUNICION

        comprobar(p.buscarMunicion(TipoMunicion.FLECHAS) == f
                && p.buscarMunicion(TipoMunicion.PIEDRAS) == pi
                && p.buscarMunicion(TipoMunicion.PERDIGONES) == pe,
                "Buscar municion");

        comprobar(f.consumirUnidad()
                && f.getCantidad() == 4
                && !vacia.consumirUnidad(),
                "Consumir municion");

        comprobar(pi.consumirUnidad()
                && pi.consumirUnidad()
                && p.buscarMunicion(TipoMunicion.PIEDRAS) == null,
                "Municion agotada");

        System.out.println(
                "OK: atributos, objetos, inventario y municion");


        // 4. EQUIPAMIENTO

        comprobar(!p.equipar(new Armadura("Ajena", 3))
                && p.getAccionesRestantes() == 2,
                "Armadura ajena");

        comprobar(p.equipar(a)
                && p.getProteccion() == 2,
                "Equipar coraza");

        comprobar(!p.equipar(a)
                && p.equipar(am),
                "Equipar armadura magica");

        comprobar(p.getFuerza() == 3
                && p.getDestreza() == 1
                && p.getHabilidadMagica() == 2
                && p.getAccionesRestantes() == 0,
                "Modificadores");

        p.desequipar(am);

        comprobar(p.getArmadura() == am,
                "Desequipar sin acciones");

        p.iniciarTurno();

        p.desequipar(am);

        comprobar(p.getProteccion() == 0
                && p.getFuerza() == 2
                && p.getHabilidadMagica() == 1
                && p.tieneObjeto(am),
                "Desequipar");

        comprobar(p.getAccionesRestantes() == 1
                && p.equipar(am),
                "Acciones de equipo");


        // 5. PUNTUACION

        comprobar(p.calcularPuntuacion() == 11
                && p.getPuntos() == 11,
                "Puntuacion sin duplicar");

        System.out.println("OK: equipo y puntuacion");


        // 6. DESCANSO Y TURNOS

        p.iniciarTurno();

        p.recibirDanio(4);

        p.consumirEnergia(3);
        p.consumirMana(2);

        p.descansar();

        comprobar(p.getSalud() == 7
                && p.getEnergia() == 5
                && p.getMana() == 5
                && p.getAccionesRestantes() == 1,
                "Descanso");

        p.descansar();
        p.descansar();

        comprobar(p.getSalud() == 8
                && p.getAccionesRestantes() == 0,
                "Limite acciones");

        p.iniciarTurno();

        p.descansar();
        p.descansar();

        p.iniciarTurno();
        p.descansar();

        comprobar(p.getSalud() == 10,
                "Salud maxima");

        try {
            p.consumirEnergia(6);
            throw new AssertionError("Energia insuficiente");
        } catch (IllegalArgumentException e) {
        }

        try {
            p.consumirMana(-1);
            throw new AssertionError("Mana negativo");
        } catch (IllegalArgumentException e) {
        }

        comprobar(p.getEnergia() == 5
                && p.getMana() == 5,
                "Recursos sin cambios");

        System.out.println("OK: descanso, turnos y recursos");


        // 7. MOVIMIENTO Y CONTENEDORES

        Casilla inicio = new Casilla(0, 0, false);

        Casilla paso = new Casilla(1, 0, false);

        Casilla muro = new Casilla(0, 1, true);

        Casilla ocupada = new Casilla(2, 0, false);

        Casilla casillaCofre = new Casilla(1, 1, false);

        Casilla lejos = new Casilla(7, 7, false);

        Personaje otro = new Personaje(
                "Lyra", 10, 10, 1, 1, 1, 5, 5);

        otro.setCasilla(ocupada);

        p.setCasilla(inicio);

        Contenedor cofre = new Contenedor(
                "Cofre", casillaCofre);

        cofre.agregarObjeto(r);

        p.iniciarTurno();

        comprobar(inicio.getOcupante() == p
                && !inicio.estaLibre(),
                "Ocupacion");

        comprobar(!p.mover(muro)
                && !p.mover(lejos)
                && !p.mover(inicio)
                && !p.mover(null)
                && !p.mover(casillaCofre),
                "Movimiento invalido");

        p.buscar(cofre);

        comprobar(!p.tieneReliquia()
                && p.getAccionesRestantes() == 2,
                "Cofre no adyacente");

        comprobar(p.mover(paso)
                && p.getCasilla() == paso
                && inicio.estaLibre()
                && paso.getOcupante() == p,
                "Movimiento valido");

        comprobar(!p.mover(ocupada)
                && !p.mover(casillaCofre)
                && p.getAccionesRestantes() == 1,
                "Casilla ocupada");

        p.buscar(cofre);

        comprobar(p.tieneObjeto(r)
                && p.tieneReliquia()
                && p.calcularPuntuacion() == 111
                && p.getAccionesRestantes() == 0,
                "Saqueo");

        comprobar(!p.mover(inicio),
                "Movimiento sin acciones");

        p.iniciarTurno();

        p.buscar(cofre);

        comprobar(p.getInventario().size() == 7
                && p.getAccionesRestantes() == 2,
                "Cofre vacio");

        otro.setCasilla(null);

        comprobar(ocupada.estaLibre()
                && otro.getCasilla() == null,
                "Liberar casilla");

        System.out.println(
                "OK: movimiento, ocupacion y contenedores");


        // 8. PERSONAJE DERROTADO

        p.recibirDanio(20);

        comprobar(!p.estaVivo()
                && p.getSalud() == 0
                && p.getAccionesRestantes() == 0,
                "Derrota");

        p.iniciarTurno();
        p.descansar();
        p.buscar(cofre);

        comprobar(!p.mover(inicio)
                && !p.equipar(a)
                && p.getSalud() == 0
                && p.getAccionesRestantes() == 0,
                "Sin acciones derrotado");

        Personaje derrotado = new Personaje(
                "Derrotado", 10, 0, 2, 1, 1, 5, 5);

        comprobar(derrotado.getAccionesRestantes() == 0,
                "Derrotado al crear");

        System.out.println("OK: derrota");


        // 9. SERIALIZACION

        ByteArrayOutputStream bytes =
                new ByteArrayOutputStream();

        try (ObjectOutputStream salida =
                new ObjectOutputStream(bytes)) {

            salida.writeObject(p);
        }

        try (ObjectInputStream entrada =
                new ObjectInputStream(
                        new ByteArrayInputStream(bytes.toByteArray()))) {

            Personaje copia = (Personaje) entrada.readObject();

            comprobar(copia.getPuntos() == 111
                    && copia.tieneReliquia()
                    && copia.getInventario().contains(copia.getArmadura())
                    && copia.getCasilla().getOcupante() == copia,
                    "Serializacion");
        }

        System.out.println("OK: serializacion");

        System.out.println("TODAS LAS PRUEBAS SUPERADAS");
    }
}