import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Reflexao
{
    public void listarAtributos(Object obj)
    {
        Field[] campos = obj.getClass().getDeclaredFields();

        System.out.println("Atributos da classe " + obj.getClass().getSimpleName() + ":");
        for (Field campo : campos)
        {
            System.out.println("- " + campo.getName());
        }
    }

    public void listarMetodos(Object obj)
    {
        Method[] metodos = obj.getClass().getDeclaredMethods();

        System.out.println("Métodos da classe " + obj.getClass().getSimpleName() + ":");
        for (Method metodo : metodos)
        {
            System.out.println("- " + metodo.getName());
        }
    }
}