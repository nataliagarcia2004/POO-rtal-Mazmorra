package mazmorra;

import java.io.*;

public class prueba1 {

    private static int comprobaciones = 0;

    private static void comprobar(boolean condicion, String mensaje) {

        if (!condicion) {
            throw new AssertionError(mensaje);
        }

        comprobaciones++;
    }

    private static void esperarError(Runnable accion, String mensaje) {

        try {
            accion.run();
        } catch (IllegalArgumentException e) {
            comprobaciones++;
            return;
        }

        throw new AssertionError(mensaje);
    }

    private static void probarLimites() {

        Personaje p = new Personaje(
                "Limites", 10, 7, 3, 2, 1, 5, 6);

        comprobar(p.getNombre().equals("Limites")
                && p.getSaludMax() == 10
                && p.getSalud() == 7
                && p.getEnergiaMax() == 5
                && p.getManaMax() == 6
                && p.getCasilla() == null,
                "Constructor y getters");

        esperarError(() -> new Personaje(
                "Error", 0, 0, 1, 1, 1, 5, 5),
                "Salud maxima invalida");

        esperarError(() -> new Personaje(
                "Error", 10, -1, 1, 1, 1, 5, 5),
                "Salud negativa");

        esperarError(() -> new Personaje(
                "Error", 10, 11, 1, 1, 1, 5, 5),
                "Salud superior a maxima");

        esperarError(() -> new Personaje(
                "Error", 10, 10, 1, 1, 1, -1, 5),
                "Energia inicial negativa");

        esperarError(() -> new Personaje(
                "Error", 10, 10, 1, 1, 1, 5, -1),
                "Mana inicial negativo");

        esperarError(() -> p.recibirDanio(-1),
                "Danio negativo");

        esperarError(() -> p.recuperarSalud(-1),
                "Curacion negativa");

        esperarError(() -> p.consumirEnergia(-1),
                "Energia negativa");

        esperarError(() -> p.consumirEnergia(6),
                "Energia insuficiente");

        esperarError(() -> p.consumirMana(-1),
                "Mana negativo");

        esperarError(() -> p.consumirMana(7),
                "Mana insuficiente");

        comprobar(p.getSalud() == 7
                && p.getEnergia() == 5
                && p.getMana() == 6,
                "Sin cambios tras errores");

        p.recuperarSalud(100);

        comprobar(p.getSalud() == 10,
                "Curacion limitada a salud maxima");

        p.consumirEnergia(5);
        p.consumirMana(6);

        comprobar(p.getEnergia() == 0
                && p.getMana() == 0,
                "Consumo exacto de recursos");

        p.descansar();

        comprobar(p.getEnergia() == 5
                && p.getMana() == 6
                && p.getSalud() == 10,
                "Restaurar maximos distintos");

        Objeto reliquia = new Reliquia("Reliquia de prueba");

        Armadura armadura = new Armadura("Cuero", 3);

        ArmaduraMagica magica = new ArmaduraMagica(
                "Magica", 2, 1, -1, 2);

        ModificadorAtributos modificador = magica;

        Municion flechas = new Municion(
                "Flechas", TipoMunicion.FLECHAS, 1);

        comprobar(reliquia.getNombre().equals("Reliquia de prueba")
                && reliquia.getValorOro() == 100
                && armadura.getPoderProteccion() == 3
                && armadura.getValorOro() == 3,
                "Nombre y valor polimorfico");

        comprobar(magica.getPoderProteccion() == 2
                && magica.getValorOro() == 2
                && modificador.getModificadorFuerza() == 1
                && modificador.getModificadorDestreza() == -1
                && modificador.getModificadorHabilidadMagica() == 2,
                "Armadura magica e interfaz");

        comprobar(TipoMunicion.values().length == 3
                && flechas.getTipo() == TipoMunicion.FLECHAS
                && flechas.getCantidad() == 1
                && flechas.getValorOro() == 1,
                "Tipo, cantidad y valor de municion");

        comprobar(flechas.consumirUnidad()
                && !flechas.consumirUnidad()
                && flechas.getCantidad() == 0
                && flechas.getValorOro() == 0,
                "Municion no negativa y valor actualizado");

        esperarError(() -> new Municion(
                "Error", TipoMunicion.FLECHAS, -1),
                "Cantidad negativa");

        Casilla inicio = new Casilla(0, 0, false);
        Casilla muro = new Casilla(1, 0, true);
        Casilla ocupada = new Casilla(0, 1, false);

        Personaje otro = new Personaje(
                "Otro", 10, 10, 1, 1, 1, 5, 5);

        otro.setCasilla(ocupada);
        p.setCasilla(inicio);

        esperarError(() -> new Casilla(-1, 0, false),
                "Coordenada negativa");

        esperarError(() -> new Casilla(8, 0, false),
                "Coordenada fuera de tablero");

        esperarError(() -> p.setCasilla(muro),
                "Colocar sobre obstaculo");

        esperarError(() -> p.setCasilla(ocupada),
                "Colocar sobre entidad");

        comprobar(p.getCasilla() == inicio
                && inicio.getOcupante() == p
                && ocupada.getOcupante() == otro,
                "Posiciones intactas");

        esperarError(() -> new Contenedor("Error", muro),
                "Contenedor en obstaculo");

        esperarError(() -> new Contenedor("Error", ocupada),
                "Contenedor en entidad");

        System.out.println(
                "OK: constructores, getters, limites y errores");
    }


    // ARMA UTILIZADA EXCLUSIVAMENTE PARA LAS PRUEBAS

    private static class ArmaPrueba extends Arma
            implements ModificadorAtributos {

        private final int mod;
        private final boolean aDistancia;
        private final boolean seRompe;

        private Municion cargada;

        ArmaPrueba(String nombre, int mod, boolean rota,
                boolean aDistancia, boolean seRompe) {

            super(nombre, 4, 2, 1, rota);

            this.mod = mod;
            this.aDistancia = aDistancia;
            this.seRompe = seRompe;
        }

        @Override
        public int getModificadorFuerza() {
            return mod;
        }

        @Override
        public int getModificadorDestreza() {
            return mod;
        }

        @Override
        public int getModificadorHabilidadMagica() {
            return mod;
        }

        @Override
        public boolean recargar(Municion m) {

            if (!aDistancia
                    || m == null
                    || m.getTipo() != TipoMunicion.FLECHAS
                    || m.getCantidad() <= 0
                    || cargada == m) {

                return false;
            }

            cargada = m;

            return true;
        }

        @Override
        public Resultado calcularResultado(
                Entidad atacante, Entidad objetivo) {

            if (atacante.getCasilla()
                    .distanciaA(objetivo.getCasilla()) != 1) {

                return null;
            }

            if (!(atacante instanceof Personaje)) {
                return null;
            }

            Personaje p = (Personaje) atacante;

            if (p.getEnergia() < 1 || p.getMana() < 1) {
                return null;
            }

            if (aDistancia
                    && (cargada == null
                    || cargada.getCantidad() == 0)) {

                return null;
            }

            p.consumirEnergia(1);
            p.consumirMana(1);

            if (aDistancia) {
                cargada.consumirUnidad();
            }

            if (seRompe) {
                registrarPifias(2);
            }

            return new Resultado(
                    seRompe ? EstadoResultado.CRITICO
                            : EstadoResultado.NORMAL,
                    2,
                    seRompe ? 2 : 0);
        }

        @Override
        public void registrarPifias(int numPifias) {

            if (numPifias > getPifiasMaximas()) {
                setRota(true);
            }
        }
    }


    // PRUEBA DE ARMAS Y COMBATE

    private static void probarArmasYCombate() {

        Personaje p = new Personaje(
                "Callan", 10, 10, 2, 1, 1, 5, 5);

        Arma a = new ArmaPrueba(
                "Hacha", 0, false, false, false);

        Arma magia = new ArmaPrueba(
                "Magica", 2, false, false, true);

        Arma rota = new ArmaPrueba(
                "Rota", 8, true, false, false);

        Arma arco = new ArmaPrueba(
                "Arco", 0, false, true, false);

        ArmaduraMagica am = new ArmaduraMagica(
                "Cota", 2, 1, 2, 3);

        Municion f = new Municion(
                "Flechas", TipoMunicion.FLECHAS, 2);

        Municion pi = new Municion(
                "Piedras", TipoMunicion.PIEDRAS, 2);

        p.agregarObjeto(a);
        p.agregarObjeto(magia);
        p.agregarObjeto(rota);
        p.agregarObjeto(arco);
        p.agregarObjeto(am);
        p.agregarObjeto(f);
        p.agregarObjeto(pi);

        comprobar(!p.equipar(rota, true)
                && p.getAccionesRestantes() == 2,
                "Arma rota");

        comprobar(!p.equipar(new ArmaPrueba(
                "Ajena", 0, false, false, false), true),
                "Arma ajena");

        comprobar(p.equiparArmaInicial(a)
                && p.getManoDerecha() == a
                && p.getAccionesRestantes() == 2,
                "Equipamiento inicial");

        comprobar(!p.equipar(a, true)
                && p.equipar(magia, false)
                && p.getManoIzquierda() == magia,
                "Ambas manos");

        comprobar(p.equipar(am)
                && p.getFuerza() == 5
                && p.getDestreza() == 5
                && p.getHabilidadMagica() == 6,
                "Modificadores combinados");

        comprobar(!p.equipar(arco, true),
                "Sin acciones");

        p.iniciarTurno();

        comprobar(p.equipar(magia, true)
                && p.getManoIzquierda() == null
                && p.getManoDerecha() == magia
                && p.getFuerza() == 5,
                "Cambiar mano");

        p.desequipar(magia);

        comprobar(p.getManoDerecha() == null
                && p.tieneObjeto(magia)
                && p.getFuerza() == 3
                && p.getAccionesRestantes() == 0,
                "Desequipar arma");

        System.out.println(
                "OK: armas, equipamiento y modificadores");

        p.iniciarTurno();

        comprobar(!p.recargarArma(a, f)
                && !p.recargarArma(arco, pi)
                && !p.recargarArma(arco, new Municion(
                        "Ajena", TipoMunicion.FLECHAS, 1)),
                "Recargas invalidas");

        comprobar(p.recargarArma(arco, f)
                && p.getAccionesRestantes() == 1,
                "Recarga valida");

        comprobar(!p.recargarArma(arco, f)
                && p.getAccionesRestantes() == 1,
                "Recarga repetida");

        comprobar(p.equipar(magia, true),
                "Equipar para combate");

        comprobar(p.calcularPuntuacion() == 20,
                "Oro, arma rota vale la mitad");

        Casilla origen = new Casilla(0, 0, false);

        p.setCasilla(origen);

        Enemigo enemigo = new Enemigo(
                TipoEnemigo.MYRIA, 1,
                new Casilla(1, 0, false));

        Enemigo lejos = new Enemigo(
                TipoEnemigo.TROLL,
                new Casilla(7, 7, false));

        comprobar(p.atacar(enemigo, magia) == null,
                "Ataque sin acciones");

        p.iniciarTurno();

        comprobar(p.atacar(enemigo, a) == null
                && p.atacar(lejos, magia) == null
                && p.getAccionesRestantes() == 2,
                "Ataques invalidos");

        Resultado resultado = p.atacar(enemigo, magia);

        comprobar(resultado != null
                && resultado.estado() == EstadoResultado.CRITICO
                && resultado.numeroImpactos() == 2
                && enemigo.getSalud() == 0
                && p.getAccionesRestantes() == 1
                && p.getEnergia() == 4
                && p.getMana() == 4,
                "Ataque, proteccion y costes delegados");

        comprobar(magia.isRota()
                && p.getManoDerecha() == null
                && p.tieneObjeto(magia)
                && p.calcularPuntuacion() == 18
                && p.getFuerza() == 3,
                "Rotura y puntuacion");

        comprobar(p.atacar(enemigo, magia) == null
                && !p.equipar(magia, false),
                "Arma rota no utilizable");

        comprobar(p.equipar(a, true),
                "Equipar arma normal");

        p.iniciarTurno();

        comprobar(p.atacar(enemigo, a) == null
                && p.getAccionesRestantes() == 2,
                "Enemigo derrotado");

        Enemigo troll = new Enemigo(
                TipoEnemigo.TROLL,
                new Casilla(0, 1, false));

        Resultado normal = p.atacar(troll, a);

        comprobar(normal != null
                && normal.estado() == EstadoResultado.NORMAL
                && troll.getSalud() == 4
                && p.getAccionesRestantes() == 1
                && p.getEnergia() == 3
                && p.getMana() == 3,
                "Proteccion absorbe todo el danio");

        p.recibirDanio(20);

        comprobar(p.atacar(troll, a) == null
                && !p.recargarArma(arco, f),
                "Personaje derrotado");

        System.out.println(
                "OK: recarga, combate delegado y rotura");
    }


    // PRUEBA DE MODIFICADORES Y RECURSOS COMBINADOS

    private static void probarDosArmasMagicasYRecursos() {

        Personaje p = new Personaje(
                "Dos manos", 10, 10, 2, 1, 1, 2, 2);

        Arma derecha = new ArmaPrueba(
                "Derecha", 1, false, false, false);

        Arma izquierda = new ArmaPrueba(
                "Izquierda", 2, false, false, false);

        ArmaduraMagica armadura = new ArmaduraMagica(
                "Cota", 2, 1, 0, 1);

        p.agregarObjeto(derecha);
        p.agregarObjeto(izquierda);
        p.agregarObjeto(armadura);

        comprobar(p.equiparArmaInicial(derecha)
                && !p.equiparArmaInicial(izquierda),
                "Equipo inicial una vez con equipo");

        comprobar(p.equipar(izquierda, false)
                && p.equipar(armadura),
                "Equipar tres objetos magicos");

        comprobar(p.getFuerza() == 6
                && p.getDestreza() == 4
                && p.getHabilidadMagica() == 5,
                "Sumar ambos brazos y armadura");

        p.iniciarTurno();

        p.desequipar(izquierda);

        comprobar(p.getFuerza() == 4
                && p.getDestreza() == 2
                && p.getHabilidadMagica() == 3
                && p.tieneObjeto(izquierda),
                "Quitar solo modificadores de mano izquierda");

        Arma arco = new ArmaPrueba(
                "Arco", 0, false, true, false);

        Municion flechas = new Municion(
                "Flechas", TipoMunicion.FLECHAS, 1);

        Municion vacia = new Municion(
                "Vacia", TipoMunicion.FLECHAS, 0);

        p.agregarObjeto(arco);
        p.agregarObjeto(flechas);
        p.agregarObjeto(vacia);

        p.iniciarTurno();

        comprobar(p.equipar(arco, true),
                "Equipar arco");

        p.setCasilla(new Casilla(0, 0, false));

        Enemigo troll = new Enemigo(
                TipoEnemigo.TROLL,
                new Casilla(1, 0, false));

        comprobar(p.atacar(troll, arco) == null
                && p.getAccionesRestantes() == 1
                && p.getEnergia() == 2
                && p.getMana() == 2,
                "Rechazo sin municion");

        comprobar(!p.recargarArma(arco, vacia)
                && p.recargarArma(arco, flechas),
                "Recarga con municion disponible");

        p.iniciarTurno();

        comprobar(p.atacar(troll, arco) != null
                && flechas.getCantidad() == 0
                && p.getEnergia() == 1
                && p.getMana() == 1
                && p.getAccionesRestantes() == 1,
                "Ataque con costes y municion simulados");

        comprobar(p.atacar(troll, arco) == null
                && p.getAccionesRestantes() == 1
                && p.getEnergia() == 1
                && p.getMana() == 1,
                "Ataque sin municion restante");

        p.consumirMana(1);

        p.iniciarTurno();

        comprobar(p.equipar(derecha, true),
                "Cambiar a cuerpo a cuerpo");

        comprobar(p.atacar(troll, derecha) == null
                && p.getEnergia() == 1
                && p.getMana() == 0
                && p.getAccionesRestantes() == 1,
                "Coste insuficiente sin consumo parcial");

        System.out.println(
                "OK: dos armas magicas, costes y municion delegados");
    }


    public static void main(String[] args) throws Exception {

        probarLimites();

        // ATRIBUTOS INICIALES

        Personaje p = new Personaje(
                "Callan", 10, 10, 2, 1, 1, 5, 5);

        comprobar(p.estaVivo()
                && p.getSalud() == 10
                && p.getSaludMax() == 10
                && p.getAccionesRestantes() == 2
                && p.getEnergia() == 5
                && p.getMana() == 5,
                "Estado inicial");

        comprobar(p.getFuerza() == 2
                && p.getDestreza() == 1
                && p.getHabilidadMagica() == 1
                && p.getProteccion() == 0,
                "Atributos iniciales");


        // OBJETOS E INVENTARIO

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


        // MUNICION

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


        // EQUIPAMIENTO Y PUNTUACION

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

        comprobar(p.calcularPuntuacion() == 11
                && p.getPuntos() == 11,
                "Puntuacion sin duplicar");

        System.out.println("OK: equipo y puntuacion");


        // DESCANSO Y TURNOS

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

        System.out.println(
                "OK: descanso, turnos y recursos");


        // MOVIMIENTO Y CONTENEDORES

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


        // DERROTA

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


        // SERIALIZACION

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

        probarArmasYCombate();

        probarDosArmasMagicasYRecursos();

        System.out.println(
                "COMPROBACIONES SUPERADAS: " + comprobaciones);

        System.out.println("TODAS LAS PRUEBAS SUPERADAS");
    }
}