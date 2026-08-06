class Lamp {
    private boolean estado;
    private int watts;
    Lamp(boolean estado) {
        this.estado = estado;
        this.watts = 60;

        //O CONSTRUTOR DA LÂMP
    }
    Lamp(boolean estado, int watts) {
        this.estado = estado;
        this.watts = watts;
        if(watts > 1000){
            this.watts = 1000;
        }
        else if (watts < 1){
            this.watts = 1;
        }
    }


//LIGAR OU DESLIGAR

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

    //SET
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



    // GET
    public boolean getEstado (){
        return estado;
    }
    public int getWatts () { return watts; }


}