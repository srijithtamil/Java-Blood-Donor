package protein;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class DonorRegistry {
	
	
	    private List<Donor> donorList;
	    private static final String CSV_FILE_PATH = "donors.csv";
	    private int nextId = 1;

	    
	    public DonorRegistry() {
	        this.donorList = new ArrayList<>();
	        loadDonorsFromCsv();
	    }

	    
	    public void addDonor(Donor donor) {
	        donorList.add(donor);
	        System.out.println("✅ Donor added successfully!");
	    }
	    
	    
	    public List<Donor> getAllDonors() {
	        return donorList;
	    }

	    
	    public List<Donor> findDonorsByBloodType(String bloodType) {
	        return donorList.stream()
	                .filter(donor -> donor.getBloodType().equalsIgnoreCase(bloodType))
	                .collect(Collectors.toList());
	    }

	    
	    public void saveDonorsToCsv() {
	        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CSV_FILE_PATH))) {
	            
	            writer.write("ID,Name,BloodType,ContactNumber,City\n");
	            
	            for (Donor donor : donorList) {
	                writer.write(donor.toCsvString() + "\n");
	            }
	            System.out.println("💾 Data successfully saved to " + CSV_FILE_PATH);
	        } catch (IOException e) {
	            System.err.println("Error saving data to CSV file: " + e.getMessage());
	        }
	    }

	    
	    private void loadDonorsFromCsv() {
	        File file = new File(CSV_FILE_PATH);
	        if (!file.exists()) {
	            return; 
	        }

	        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
	            String line;
	            reader.readLine(); 

	            while ((line = reader.readLine()) != null) {
	                String[] data = line.split(",");
	                if (data.length == 5) {
	                    int id = Integer.parseInt(data[0]);
	                    Donor donor = new Donor(id, data[1], data[2], data[3], data[4]);
	                    donorList.add(donor);
	                    if (id >= nextId) {
	                        nextId = id + 1; 
	                    }
	                }
	            }
	            System.out.println("📋 Previous donor data loaded from " + CSV_FILE_PATH);
	        } catch (IOException | NumberFormatException e) {
	            System.err.println("Error loading data from CSV file: " + e.getMessage());
	        }
	    }
	    
	    
	    public int getNextId() {
	        return nextId++;
	    }
	}

