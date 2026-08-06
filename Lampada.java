class Lampada {
    private boolean estado;
    private int watts;
    Lampada( boolean estado) {
        this.estado = estado;
        this.watts = 60;
    }
    Lampada( boolean estado, int watts) {
        this.estado = estado;
        this.watts = watts;
        if(watts > 1000){
            this.watts = 1000;
        }
        else if (watts < 1){
            this.watts = 1;
        }
    }
    public void interruptor(boolean estado){
        if (estado){
            estado = false;
            System.out.println("Apagada");
            System.out.println("Watts: " + this.watts);

        }
        else {
            estado = true;
            System.out.println("Acesa");
            System.out.println("Watts: " + this.watts);
        }
    }

    public void teste(boolean estado){
        if (estado){
            System.out.println("Acesa");
            System.out.println("Watts: " + this.watts);

        }
        else {
            System.out.println("Apagada");
            System.out.println("Watts: " + this.watts);

        }
    }
    public boolean getEstado (){
        return estado;
    }
    public int getWatts () { return watts; }
    public void setWatts(int watts){
        this.watts = watts;
        if(watts > 1000){
            this.watts = 1000;
        }
        else if (watts < 1){
            this.watts = 1;
        }
    }
    public void setEstado (boolean estado){
        this.estado = estado;
    }


}