public class PetMachine {

    private boolean clean = true;
    private int water = 30;
    private int shampoo = 10;
    private Pet pet = null;

    public void takeAShower(){
        if (this.pet == null){
            System.out.println("Coloque o pet na máquina para iniciar o banho");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        System.out.println("O pet "+ pet.getName() + " foi limpo");
    }

    public void addWater(){
        if (water == 30){
            System.out.println("A capacidade de água da máquina está no máximo");
            return;
        } else if (water > 30){
            water = 30;
            System.out.println("A capacidade de água da máquina está no máximo");
            return;
        } else if (water+2 > 30) {
            water = 30;
            return;
        }

        water += 2;
    }

    public void addShampoo(){
        if (shampoo == 10){
            System.out.println("A capacidade de shampoo da máquina está no máximo");
            return;
        } else if (shampoo > 10){
            shampoo = 10;
            System.out.println("A capacidade de shampoo da máquina está no máximo");
            return;
        } else if (shampoo+2 > 10) {
            shampoo = 10;
            return;
        }

        shampoo += 2;
    }

    public int getShampoo() {
        return shampoo;
    }

    public int getWater() {
        return water;
    }

    public boolean hasPet(){
        return pet != null;
    }

    public void setPet(Pet pet) {
        if(!this.clean){
            System.out.println("A máquina está suja, para colocar pet é necessário limpa-la");
            return;
        }

        if (hasPet()){
            System.out.println("O pet "+ this.pet.getName()+ "está na máquina nesse momento");
            return;
        }

        this.pet = pet;
        System.out.println("O pet "+pet.getName()+ " foi colocado na máquina");
    }

    public void removePet(){
        if (this.pet == null){
            System.out.println("Não tem pet na máquina");
            return;
        }

        this.clean = this.pet.isClean();
        System.out.println("O pet "+ this.pet.getName() + " foi retirado da máquina");
        this.pet = null;
    }

    public void wash(){
        if(this.clean) {
            System.out.println("A máquina já está limpa");
            return;
        }

        this.water -= 3;
        this.shampoo -= 1;
        this.clean = true;
        System.out.println("A máquina foi limpa");

    }

}
