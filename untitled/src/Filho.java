class Filho extends Pessoa
{
    private int peso;

    public int getPeso()
    {
        return peso;
    }

    public void setPeso(int peso)
    {
        this.peso = peso;
    }

    @Override
    public String getTipoVoz()
    {
        return "Filho";
    }
}