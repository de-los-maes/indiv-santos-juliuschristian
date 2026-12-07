package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegistrationSimulator_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Dial USSD Code (Smart: *123#)
        String ussd = "";
        while (!ussd.equals("*123#")) {
            System.out.println("Dial *123# to access Smart Services");
            System.out.print("Enter USSD Code: ");
            ussd = scanner.nextLine();

            if (!ussd.equals("*123#")) {
                System.out.println("Invalid USSD Code. Please try again.\n");
            }
        }

        // 2. Main Menu
        System.out.println("\n\t* Load Registration *");
        System.out.println("    [1] MAGIC DATA");
        System.out.println("    [2] POWER ALL");
        System.out.println("    [3] ALL DATA");
        System.out.println("    [4] UNLI 5G");
        System.out.println("    [5] ALLNET");
        System.out.print("Enter a choice: ");
        int mainChoice = scanner.nextInt();

        String promoName = "";
        String promoDetails = "";

        // 3. Sub-menus
        switch (mainChoice) {
            case 1 -> {
                System.out.println("\n\t*** MAGIC DATA Promos ***");
                System.out.println("    [1] MAGIC DATA 99");
                System.out.println("    [2] MAGIC DATA 149");
                System.out.println("    [3] MAGIC DATA 249");
                System.out.print("Enter a choice: ");
                int subChoice = scanner.nextInt();

                switch (subChoice) {
                    case 1 -> {
                        promoName = "MAGIC DATA 99";
                        promoDetails = "2 GB No Expiry Data for all sites";
                    }
                    case 2 -> {
                        promoName = "MAGIC DATA 149";
                        promoDetails = "3 GB No Expiry Data for all sites";
                    }
                    case 3 -> {
                        promoName = "MAGIC DATA 249";
                        promoDetails = "8 GB No Expiry Data for all sites";
                    }
                    default -> {
                        System.out.println("Invalid Option.");
                        return; // Ends the program immediately
                    }
                }
            }
            case 2 -> {
                System.out.println("\n\t*** POWER ALL Promos ***");
                System.out.println("    [1] POWER ALL 75");
                System.out.println("    [2] POWER ALL W/ TIKTOK 149");
                System.out.println("    [3] POWER ALL W/ FB 449");
                System.out.print("Enter a choice: ");
                int subChoice = scanner.nextInt();

                switch (subChoice) {
                    case 1 -> {
                        promoName = "POWER ALL 75";
                        promoDetails = "2 GB data + 2 GB data daily for all sites and apps, 3 days";
                    }
                    case 2 -> {
                        promoName = "POWER ALL W/ TIKTOK 149";
                        promoDetails = "6 GB data + 2 GB data daily for all sites and apps + Unli TikTok, 7 days";
                    }
                    case 3 -> {
                        promoName = "POWER ALL W/ FB 449";
                        promoDetails = "30 GB data for all sites and apps + Unli 5G + Unli Facebook, IG, Messenger + Unli calls and texts, 28 days";
                    }
                    default -> {
                        System.out.println("Invalid Option.");
                        return; // Ends the program immediately
                    }
                }
            }
            case 3 -> {
                System.out.println("\n\t*** ALL DATA Promos ***");
                System.out.println("    [1] ALL DATA 50");
                System.out.println("    [2] ALL DATA 299");
                System.out.println("    [3] ALL DATA+ 149");
                System.out.print("Enter a choice: ");
                int subChoice = scanner.nextInt();

                switch (subChoice) {
                    case 1 -> {
                        promoName = "ALL DATA 50";
                        promoDetails = "2 GB open-access data for all sites and apps, 3 days";
                    }
                    case 2 -> {
                        promoName = "ALL DATA 299";
                        promoDetails = "24 GB open-access data for all sites and apps, 30 days";
                    }
                    case 3 -> {
                        promoName = "ALL DATA+ 149";
                        promoDetails = "6 GB data for all sites and apps + Unli calls and texts, 7 days";
                    }
                    default -> {
                        System.out.println("Invalid Option.");
                        return; // Ends the program immediately
                    }
                }
            }
            case 4 -> {
                System.out.println("\n\t*** UNLI 5G Promos ***");
                System.out.println("    [1] UNLI 5G w/ NSD 85");
                System.out.println("    [2] UNLI 5G+ w/ NSD 115");
                System.out.println("    [3] UNLI 5G+ w/ NSD 225");
                System.out.print("Enter a choice: ");
                int subChoice = scanner.nextInt();

                switch (subChoice) {
                    case 1 -> {
                        promoName = "UNLI 5G w/ NSD 85";
                        promoDetails = "Unli 5G data + Non-Stop Data in 4G areas";
                    }
                    case 2 -> {
                        promoName = "UNLI 5G+ w/ NSD 115";
                        promoDetails = "Unli 5G data + Non-Stop Data in 4G areas + Unli all-net calls and texts, 3 days";
                    }
                    case 3 -> {
                        promoName = "UNLI 5G+ w/ NSD 225";
                        promoDetails = "Unli 5G data + Non-Stop Data in 4G areas + Unli all-net calls and texts, 7 days";
                    }
                    default -> {
                        System.out.println("Invalid Option.");
                        return; // Ends the program immediately
                    }
                }
            }
            case 5 -> {
                System.out.println("\n\t*** ALLNET Promos ***");
                System.out.println("    [1] ALLNET 20");
                System.out.println("    [2] ALLNET 50");
                System.out.println("    [3] POWER ALL W/ FB 449");
                System.out.print("Enter a choice: ");
                int subChoice = scanner.nextInt();

                switch (subChoice) {
                    case 1 -> {
                        promoName = "ALLNET 20";
                        promoDetails = "50 MB for all sites and apps + Unli all-net calls and texts, 1 day";
                    }
                    case 2 -> {
                        promoName = "ALLNET 50";
                        promoDetails = "500 MB for all sites and apps + Unli all-net calls and texts";
                    }
                    case 3 -> {
                        promoName = "ALL ACCESS+ 99";
                        promoDetails = "5 GB for all sites and apps + Unli all-net calls and texts";
                    }
                    default -> {
                        System.out.println("Invalid Option.");
                        return; // Ends the program immediately
                    }
                }
            }
            default -> {
                System.out.println("Invalid Option.");
                return;
            }
        }

        // 4. Promo Details Menu (Isang beses lang isusulat para sa lahat ng promos!)
        System.out.println("\n\t*** " + promoName + " Promo ***");
        System.out.println("-> " + promoDetails);
        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Exit");
        System.out.print("Enter a choice: ");
        int actionChoice = scanner.nextInt();

        if (actionChoice == 1) {
            System.out.println("\nYou are now subscribed to " + promoName);
        } else if (actionChoice == 2) {
            System.out.println("Exiting...");
        } else {
            System.out.println("Invalid Option.");
        }
    }
}