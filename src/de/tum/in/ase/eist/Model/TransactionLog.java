package de.tum.in.ase.eist.Model;

import java.util.*;

// Sequential log of all Transactions
// Must implement the following methods:
// - insertTransaction(Transaction transaction): boolean
// - begin(): Transaction
// - next(Transaction transaction): Transaction
//
// DO NOT CHANGE THE EXISTING METHOD SIGNATURES
// Add any fields you like
// You may add private helper methods
public class TransactionLog {
    // Add fields here
    //
	// Constructor
	// TODO L03P02 Model 1.1:Implement the Constructor in TransactionLog

		//lo can only take new transactions (existing ones should not be added again -> set?) -> add in set returns true if it was added
	List<Transaction> log;
	//Set<Transaction> log;
	public TransactionLog() {
		log = new ArrayList<>();
		//log = new HashSet<>();
	}

    // Append a Transaction to the TransactionLog
    // Returns true when succesful
	// TODO L03P02 Model 1.2: Implement the insertTransaction method in TransactionLog
	public boolean insertTransaction(Transaction transaction) {
        boolean answer;
		if(transaction == null){
			answer = false;
		}else {
			answer = log.add(transaction);
		}
		return answer;
	}

    // Returns the first Transaction in the TransactionLog
	// TODO L03P02 Model 1.3: Implement the begin method in TransactionLog
	public Transaction begin() {
		if(log == null || log.isEmpty()){
			return null;
		}for (Transaction t : log){
			if(t != null){
				return t;
			}
		}
	return null;
	}

    // Given a Transaction, returns the next Transaction in the TransactionLog
    // Returns null if the given Transaction is not in the TransactionLog
    // Returns null if there is no succeeding Transaction
	// TODO L03P02 Model 1.4: Implement the next method in TransactionLog
	public Transaction next(Transaction transaction) {
		if(log == null || log.isEmpty() || transaction == null){
			return null;
		}

		for (int i = 0; i < log.size(); i++) {
			if(log.get(i) == transaction){
				if(i+1 < log.size()){
					return log.get(i+1);
				}
				else return null;
			}

		}return null;
	}

}
