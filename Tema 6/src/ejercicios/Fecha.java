package ejercicios;

import java.util.Objects;

public class Fecha  {

    private int dia;
    private int mes;
    private int anio;


    public Fecha(int dia, int mes, int anio) {
        if (fechaValida(dia, mes, anio)) {
            this.dia = dia;
            this.mes = mes;
            this.anio = anio;
        } 
    }


    private boolean esBisiesto(int anio) {
        return anio % 4 == 0;
    }


    private int diasMes(int mes, int anio) {
        switch (mes) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return esBisiesto(anio) ? 29 : 28;
            default:
                return -1;
        }
    }


    private boolean fechaValida(int dia, int mes, int anio) {
        if (anio < 0 || mes < 1 || mes > 12) return false;
        int dias = diasMes(mes, anio);
        return dia >= 1 && dia <= dias;
    }

   
    public void incrementarAnio() {
        if (fechaValida(dia, mes, anio + 1)) {
            anio++;
        }
    }


    public void incrementarMes() {
        int nuevoMes = mes + 1;
        int nuevoAnio = anio;

        if (nuevoMes > 12) {
            nuevoMes = 1;
            nuevoAnio++;
        }

        if (fechaValida(dia, nuevoMes, nuevoAnio)) {
            mes = nuevoMes;
            anio = nuevoAnio;
        } else {
            dia = diasMes(nuevoMes, nuevoAnio);
            mes = nuevoMes;
            anio = nuevoAnio;
        }
    }


    public void incrementarDia() {
        dia++;
        if (dia > diasMes(mes, anio)) {
            dia = 1;
            mes++;
            if (mes > 12) {
                mes = 1;
                anio++;
            }
        }
    }

  
    public void setDia(int dia) {
        if (fechaValida(dia, this.mes, this.anio)) {
            this.dia = dia;
        } else {
            throw new IllegalArgumentException("Día no válido");
        }
    }

    public void setMes(int mes) {
        if (fechaValida(this.dia, mes, this.anio)) {
            this.mes = mes;
        }
    }

    public void setAnio(int anio) {
        if (fechaValida(this.dia, this.mes, anio)) {
            this.anio = anio;
        } 
    }

    
    
    @Override
   	public int hashCode() {
   		return Objects.hash(dia, mes, anio);
   	}


	@Override
    public String toString() {
        return super.toString() + ":" + dia + ":" + mes + ":" + anio;
    }


    
}


