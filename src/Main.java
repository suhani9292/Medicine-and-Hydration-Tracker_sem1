import java.util.*;
class Medicine
{
    String mName,mDosage,mTime;
    boolean mTaken;

    Medicine(String mName,String mDosage,String mTime)
    {
        this.mName=mName;
        this.mDosage=mDosage;
        this.mTime=mTime;
        this.mTaken=false;
    }

    void today()
    {
        System.out.println("Name="+mName+",Dosage="+mDosage+",Time="+mTime+",Taken="+(mTaken?"Yes":"No"));
    }
}

class Hydration
{
    int waterGoal,wg;

    void hydration(int waterGoal)
    {
        this.waterGoal=waterGoal;
        wg=waterGoal;
    }
    int gs;
    int remg(int gls)
    {
        if(waterGoal==0)
        {
            System.out.println("Add Water Goal first!");
            return 0;
        }
        if(gls==0)
        {
            System.out.println("\nYou need to drink more water,Stay hydrated!");
            return 1;
        }
        if(wg>=gls)
        {
            System.out.println("\nYour Water Goal:"+waterGoal);
            System.out.println("\nThe glasses of water you drank before:"+(gs));
            gs+=gls;
            int rem=wg-gls;
            wg=rem;
            if(rem==0)
            {
                System.out.println("\nHurray! You reached your Daily Water Goal!");
            }
            System.out.println("Remaining glasses of water to drink:"+wg);
        }
        else
        {
            System.out.println("\nYour Water Goal:"+waterGoal);
            System.out.println("You drank water more than your goal!which is "+(gs+gls)+" glasses of water.");
        }
        return wg;
    }

    void hReset()
    {
        waterGoal=0;
        wg=0;
        gs=0;
    }
}

class Tracker
{
    Scanner sc=new Scanner(System.in);
    Medicine[] med=new Medicine[100];
    Hydration hyd=new Hydration();
    int medCount=0;
    String username;

    Tracker(String username)
    {
        this.username=username;
    }

    void addMed(String mName,String mDosage,String mTime)
    {
        if(medCount<med.length)
        {
            med[medCount++] = new Medicine(mName,mDosage,mTime);
            System.out.println("\nMedicine added successfully!");
        }
    }

    void medToday()
    {
        System.out.println("\nMedicines of the day:");
        boolean check=false;
        for (int i=0;i<medCount;i++)
        {
            med[i].today();
            check=true;
        }
        if(check==false)
        {
            System.out.println("No medicines scheduled for the day");
        }
    }

    void markTaken()
    {
        System.out.print("Enter name of the medicine:");
        String mT=sc.nextLine();
        boolean check=false;
        for(int i=0;i<medCount;i++)
        {
            if(med[i].mName.equals(mT))
            {
                med[i].mTaken=true;
                check=true;
                System.out.println("marked as taken!");
            }
        }
        if(check==false)
        {
            System.out.println("\nMedicine not found");
        }
    }

    void viewPending()
    {
        System.out.println("\nPending medicines of the day:");
        boolean check=false;
        for (int i=0;i<medCount;i++)
        {
            if(med[i].mTaken==false)
            {
                med[i].today();
                check=true;
            }
        }
        if(check==false)
        {
            System.out.println("No pending medicines \nWell done "+username+"! One step closer to feeling better!");
        }
    }

    void reset()
    {
        for(int i=0;i<medCount;i++)
        {
            med[i]=null;
        }
        medCount=0;
        System.out.println("\nStatus reset successfully!");
    }

    void waterIntake()
    {
        System.out.print("\nAdd your daily water goal(in glasses):");
        int waterGoal=sc.nextInt();
        if(waterGoal<=0)
        {
            System.out.println("\nInvalid Water Goal Added!");
            return;
        }
        hyd.hydration(waterGoal);
        System.out.println("Water Goal Added Successfully!");
    }

    void rem()
    {
        System.out.print("\nHow many glasses of water you drank now:");
        int gls=sc.nextInt();
        int r=hyd.remg(gls);
        if(r==0)
        {
            return;
        }
        System.out.println("\nYou are doing Well "+username+"! keep it up!");
        System.out.println("Drink Water,Stay cool,Stay refreshed.");
    }

    void hydReset()
    {
        hyd.hReset();
        System.out.println("Status reset successfully!");
    }
}
class Main
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your name:");
        String username=sc.nextLine();
        Tracker trac=new Tracker(username);
        System.out.println("\nWelcome To Medicine & Hydration Tracker "+username+"!");
        System.out.println("Stay Healthy By Tracking Your Medicines and Water Intake Effortlessly");
        while(true)
        {
            System.out.println("\n1.Medicine Tracker");
            System.out.println("2.Hydration Tracker");
            System.out.print("\nEnter your choice:");
            int ch=sc.nextInt();

            if(ch==1)
            {
                System.out.println("\nWelcome back! Let's keep your health on track.");
                while(true)
                {
                    System.out.println("_________________________");
                    System.out.println("1.Add Medicine Schedule");
                    System.out.println("2.View Daily Medicine Schedule");
                    System.out.println("3.Mark Medicine as Taken");
                    System.out.println("4.View Pending Medicines");
                    System.out.println("5.Reset Daily Medicine Status");
                    System.out.println("6.Return to Main menu");
                    System.out.println("7.Exit to System");
                    System.out.println("--------------------------");
                    System.out.print("Enter your choice:");
                    int ch1=sc.nextInt();
                    sc.nextLine();

                    switch(ch1)
                    {
                        case 1:System.out.print("Enter name of Medicine:");
                            String mName=sc.nextLine();
                            System.out.print("Enter dosage of Medicine:");
                            String mDosage=sc.nextLine();
                            System.out.print("Enter timing of Medicine:");
                            String mTime=sc.nextLine();
                            trac.addMed(mName,mDosage,mTime);
                            break;

                        case 2:trac.medToday();break;

                        case 3:trac.markTaken();break;

                        case 4:trac.viewPending();break;

                        case 5:trac.reset();break;

                        case 6:System.out.println("\nReturning to main menu.");break;

                        case 7:System.out.println("Thanks for using our app "+username+"!\nVisit again.");
                            System.exit(0);

                        default:System.out.println("Invalid choice");
                    }
                    if(ch1==6)
                    {
                        break;
                    }
                }
            }
            else if(ch==2)
            {
                System.out.println("\nWater today,greatness tomorrow!Stay hydrated and unstoppable!");
                while(true)
                {
                    System.out.println("_________________________");
                    System.out.println("1.Track your Daily Water Intake");
                    System.out.println("2.View Remaining Water Goal");
                    System.out.println("3.Reset Water Intake");
                    System.out.println("4.Return to Main menu");
                    System.out.println("5.Exit to System");
                    System.out.println("--------------------------");
                    System.out.print("Enter your choice:");
                    int ch2=sc.nextInt();
                    sc.nextLine();

                    switch(ch2)
                    {
                        case 1:trac.waterIntake();break;

                        case 2:trac.rem();break;

                        case 3:trac.hydReset();break;

                        case 4:System.out.println("\nReturning to main menu.");break;

                        case 5:System.out.println("Thanks for using our app "+username+"!\nVisit again.");
                            System.exit(0);

                        default:System.out.println("Invalid choice");
                    }
                    if(ch2==4)
                    {
                        break;
                    }

                }
            }
            else
            {
                System.out.println("Invalid choice");
            }
        }
    }
}