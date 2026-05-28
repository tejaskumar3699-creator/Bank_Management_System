package Entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;

@Entity
public class AccDetails {

	@Id
	private int Acc_No;
	private String customerName;
	private double Acc_Balanace;
	private String BranchName;
	private String Password="1234";
	
	public int getAcc_No() {
		return Acc_No;
	}
	public void setAcc_No(int Acc_No) {
		this.Acc_No=Acc_No;
	}
	
	
	public String getName() {
		return customerName;
	}
	public void setName(String cust_name) {
		this.customerName=cust_name;
	}
	
	public double getBalance() {
		return Acc_Balanace;
	}
	public void setBalance(double balance) {
		this.Acc_Balanace=balance;
	}
	//Hello World
	public String getBranch() {
		return BranchName;
	}
	public void setBranch(String Branch) {
		this.BranchName=Branch;
	}
	
	
}