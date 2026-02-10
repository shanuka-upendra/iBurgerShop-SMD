import java.util.*;
class iburger{
		public static String[] orderIdArray={"B0001","B0002","B0003","B0004","B0005","B0006"};
		public static String[] customerNameArray={"Nimal","Kamal","Nimal","Nimal","Shanuka","Kalana"};
		public static String[] customerIdArray={"0771234567","0777654321","0771234567","0771234567","0775456105","0770102034"};
		public static int[] orderQtyArray={1,5,1,7,4,2};
		public static int[] orderStatusArray={0,1,0,2,0,1};
		
		public static double BURGERVALUE=500;
		public static final int PREPARING=0;
		public static final int DELIVERED=1;
		public static final int CANCEL=2;

		public static void main(String args[]){
			homepage();
		}
		
		//the homepage--------------------------------------------------
		public static void homepage(){
			Scanner input=new Scanner(System.in);
			L1:do{
				clearConsole();
				System.out.println("-------------------------------------------");
				System.out.println("|       	iHungry Burger            |");
				System.out.println("-------------------------------------------");
				System.out.println();
				System.out.print("[1] Place Order ");
				System.out.print("\t[2] Search Best Customer");
				System.out.print("\n[3] Search Order");
				System.out.print("\t[4] Search Customer");
				System.out.print("\n[5] View Orders ");
				System.out.print("\t[6] Update Order Details");
				System.out.print("\n[7] Exit");
				System.out.println();
				
				System.out.println();
				System.out.print("Enter an option to continue > ");
				int op=input.nextInt();
				if(op==1){
					delay();
					addNewOrder();
				}else if(op==2){
					delay();
					searchBestCustomer();
				}else if(op==3){
					delay();
					searchOrder();
				}else if(op==4){
					delay();
					searchCustomerDetails();
				}else if(op==5){
					delay();
					viewOrders();
				}else if(op==6){
					delay();
					updateOrderDetails();
				}else if(op==7){
					delay();
					delay();
					exit();
				}else{
					System.out.println("Wrong Option...,Try Again...");
				}		
			}while(true);
		}
		
		//Place Order---------------------------------------------------
		public static void addNewOrder(){
		Scanner input=new Scanner(System.in);
			L1:do{
				clearConsole();
				String orderId=generateOrderId();
				System.out.println("Order Id - "+orderId);
				System.out.println("================");
				System.out.println();
				System.out.println();
				
				System.out.print("Enter Customer ID (Phone no.): ");
				String custId=input.next();
				delay();
				
				if(!isValidCutomerId(custId)){
					L2:do{System.out.println("Invalid customer id...");
					System.out.print("\tDo you want to goto the homepage (Y/N) : ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						break L1;
					}else if(op=='N'|op=='n'){
						continue L1;
					}else{
						System.out.println("\tInvalid option/ try again...");
						continue L2;
						}
					}while(true);
				}
				int index=indexOfCustomerId(custId);
				String custName="";
				if(index!=-1){
					custName=customerNameArray[index];
					System.out.println("Customer Name: "+custName);
				}else{
					System.out.print("Customer Name : ");
					custName=input.next();
				}
				delay();
				System.out.print("Enter Burger Qty : ");
				int orderQty=input.nextInt();
				
				double total=(double)orderQty*BURGERVALUE;
				System.out.println("Total Value - "+total);
				
				
				extendArrays();
				int lastIndex=orderIdArray.length-1;
				
				delay();
				System.out.print("\tAre you confirm the order : ");
				char op=input.next().charAt(0);
				delay();			
				if(op=='y' || op=='Y'){
					orderIdArray[lastIndex]=orderId;
					customerIdArray[lastIndex]=custId;
					customerNameArray[lastIndex]=custName;
					orderQtyArray[lastIndex]=orderQty;
					orderStatusArray[lastIndex]=PREPARING;
					
					System.out.println("\n\tYour Order is enter to the system successfully...");
						System.out.println("\nDo you want to place another order (Y/N):");
						char op2=input.next().charAt(0);
						delay();
							if(op2=='Y'|| op2=='y'){
								continue;
							}else{
								return;
							}
						}else{
							return;
						}
			}while(true);
		}
		
		//Search Best Customer------------------------------------------
		public static void searchBestCustomer(){
		Scanner input=new Scanner(System.in);
			L1:do{
				//getting CustomerId , CustomerName & Total
				clearConsole();
				delay();
				String[]dupRemCustArray=new String[0];
				for (int i = 0; i <customerIdArray.length; i++){
					if(!search(dupRemCustArray,customerIdArray[i])){
						String[] tempCustomerIdArray=new String[dupRemCustArray.length+1];
						for(int j=0; j<dupRemCustArray.length; j++){
							tempCustomerIdArray[j]=dupRemCustArray[j];
						}
						tempCustomerIdArray[tempCustomerIdArray.length-1]=customerIdArray[i];
						dupRemCustArray=tempCustomerIdArray;
					}
				}
				String[] dupCustNameArray=new String[0];
				for (int i = 0; i <customerNameArray.length; i++){
					if(!search(dupCustNameArray,customerNameArray[i])){
						String[] tempCustomerNameArray=new String[dupCustNameArray.length+1];
						for(int j=0; j<dupCustNameArray.length; j++){
							tempCustomerNameArray[j]=dupCustNameArray[j];
						}
						tempCustomerNameArray[tempCustomerNameArray.length-1]=customerNameArray[i];
						dupCustNameArray=tempCustomerNameArray;
					}
				}
				
				double[] totalAmountArray=new double[dupRemCustArray.length];
				for (int i = 0; i <dupRemCustArray.length; i++){
					double total=0;
					for(int j = 0; j<customerIdArray.length; j++){
						if(dupRemCustArray[i].equalsIgnoreCase(customerIdArray[j])){
							total+=orderQtyArray[j];
						}
					}
					totalAmountArray[i]=total*BURGERVALUE;
				}
				
				//sorting the array-------
				int size=dupRemCustArray.length;
				for (int i =size-1; i>0; i--){
					for(int j=0; j<i; j++){
						if(totalAmountArray[j]<totalAmountArray[j+1]){
							double tempTotal=totalAmountArray[j];
							totalAmountArray[j]=totalAmountArray[j+1];
							totalAmountArray[j+1]=tempTotal;
							
							String tempId=dupRemCustArray[j];
							dupRemCustArray[j]=dupRemCustArray[j+1];
							dupRemCustArray[j+1]=tempId;
							
							String tempName=dupCustNameArray[j];
							dupCustNameArray[j]=dupCustNameArray[j+1];
							dupCustNameArray[j+1]=tempName;
						}
					}	
				}
				System.out.println("-----------------------------------------------------------------------------");
				System.out.println("|                           Best Customer                                 |");
				System.out.println("-----------------------------------------------------------------------------");
				System.out.println();
				System.out.println("--------------------------------------");
				System.out.println("Customer ID \tName \t\tTotal");
				System.out.println("--------------------------------------");
				for (int i = 0; i < dupRemCustArray.length; i++){
					System.out.print(dupRemCustArray[i]+"\t"+dupCustNameArray[i]+"\t\t"+totalAmountArray[i]);
					System.out.println("\n--------------------------------------");
				}
				
				L2:do{
					delay();
					System.out.println();
					System.out.print("\nDo you want to goto the home page (Y/N) : ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						break L1;
					}else if(op=='N'|op=='n'){
						continue L1;
					}else{
						System.out.println("\tInvalid option/ try again...");
						continue L2;
					}
			
				}while(true);
			}while(true);	
		}
		
		//Search Order--------------------------------------------------
		public static void searchOrder(){
			Scanner input=new Scanner(System.in);
			L1:do{
				clearConsole();
				delay();
				System.out.println("-----------------------------------------------------------------------------");
				System.out.println("|                          Search Order Details                             |");
				System.out.println("-----------------------------------------------------------------------------");
				System.out.println();
				
				System.out.print("Input Order Id : ");
				String OrderId=input.next();
				delay();
				int index=indexOfOrderId(OrderId);
				if(index==-1){
					System.out.print("Invalid Order ID.");
					L2:do{
						System.out.print("Do you want to search again(Y/N) : ");
						char op=input.next().charAt(0);
						if(op=='Y'|op=='y'){
							continue L1;
						}else if(op=='N'|op=='n'){
							break L1; //return;
						}else{
							System.out.println("Wrong option/try again...");
							continue L2;
						}
					}while(true);
				}
				
				double total=orderQtyArray[index]*BURGERVALUE;
				System.out.println("---------------------------------------------------------------------------");
				System.out.println("OrderID\tCustomerID\tName\tQuantity\tOrderValue\tOrderStatus|");
				System.out.println(orderIdArray[index]+"  \t"+customerIdArray[index]+"\t"+customerNameArray[index]+"\t"+orderQtyArray[index]+"\t        "+total+"\t        "+getStatusText(orderStatusArray[index])+"|");
				System.out.println("---------------------------------------------------------------------------");
				System.out.println();
				L2:do{
					delay();
					System.out.print("Do you want to search another order details (Y/N) : ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						continue L1;
					}else if(op=='N'|op=='n'){
						break L1; //return;
					}else{
						System.out.println("Wrong option/try again...");
						continue L2;
					}
				}while(true);
			}while(true);
		}
		
		//Search Customer Deatils---------------------------------------
		public static void searchCustomerDetails(){
			Scanner input=new Scanner(System.in);
			
		L1:do{
			clearConsole();
			System.out.println("-----------------------------------------------------------------------------");
			System.out.println("|                          Search Customer Details                             |");
			System.out.println("-----------------------------------------------------------------------------");
			System.out.println();
			
			System.out.print("Input customer Id : ");
			String CustId=input.next();
			delay();
			int index=indexOfCustomerId(CustId);
			
			//Check the valid or not------
			if(index==-1){
				System.out.println();
				delay();
				System.out.println("\tThis customer ID is not added yet....");
				System.out.println();
				L2:do{
					System.out.print("Do you want to search another customer details (Y/N) : ");
					char op=input.next().charAt(0);
					delay();
					if(op=='Y'|op=='y'){
						continue L1;
					}else if(op=='N'|op=='n'){
						break L1; //return;
					}else{
						System.out.println("Wrong option/try again...");
						continue L2;
					}
				}while(true);
			}
			delay();
			System.out.println("Customer ID - "+customerIdArray[index]);
			System.out.println("Name - "+customerNameArray[index]);
			System.out.println();
			System.out.println("Customer Order Details");
			System.out.println("======================");
			System.out.println();
			System.out.println();
			
			
			System.out.println("--------------------------------------------");
			System.out.println("Order_Id\tOrder_Quantity\t Total Value");
			System.out.println("--------------------------------------------");
			
			for (int i = 0; i <customerIdArray.length; i++){
				if(customerIdArray[i].equalsIgnoreCase(CustId)){
				double total=orderQtyArray[i]*BURGERVALUE;
				System.out.println(orderIdArray[i]+"\t\t"+orderQtyArray[i]+"\t\t "+total);
				}
			}
			
			L2:do{
				delay();
				System.out.print("\nDo you want to search another customer details (Y/N) : ");
				char op=input.next().charAt(0);
				if(op=='Y'|op=='y'){
					continue L1;
				}else if(op=='N'|op=='n'){
					break L1; //return;
				}else{
					System.out.println("Wrong option/try again...");
					continue L2;
					}
				}while(true);
			}while(true);
		}
		
		//View Orders---------------------------------------------------
		public static void viewOrders(){
		Scanner input=new Scanner(System.in);
			
			L1:do{
				clearConsole();
				delay();
				System.out.println("-----------------------------------------------------------------------------");
				System.out.println("|                           View Order List                                 |");
				System.out.println("-----------------------------------------------------------------------------");
				System.out.println();
				System.out.println("[1] Delivered Order");
				System.out.println("[2] Preparing Order");
				System.out.println("[3] Cancel Order");
				
				System.out.println("Enter an option to continue > ");
				int orderStatus=input.nextInt();
				delay();
			
				if(orderStatus==1){
					printViewOrders(DELIVERED);
				}else if(orderStatus==2){
					printViewOrders(PREPARING);
				}else if(orderStatus==3){
					printViewOrders(CANCEL);
				}else{
					System.out.println();
					System.out.println("Wrong Option.....");
					System.out.println();
					L2:do{
						delay();
						System.out.print("Do you want to input an option again (Y/N) : ");
						char op=input.next().charAt(0);
						if(op=='Y'|op=='y'){
							continue L1;
						}else if(op=='N'|op=='n'){
							break L1; //return;
						}else{
							System.out.println("Wrong option/try again...");
							continue L2;
						}
					}while(true);
				}
				
			}while(true);
		}
		
		//Update Order Details------------------------------------------	
		public static void updateOrderDetails(){
		Scanner input=new Scanner(System.in);
			L1:do{
				clearConsole();
				System.out.println("-----------------------------------------------------------------------------");
				System.out.println("|                           Update Order Details                                 |");
				System.out.println("-----------------------------------------------------------------------------");
				System.out.println();
				
				System.out.print("Enter Order Id : ");
				String OrderId=input.next();
				delay();
				int index=indexOfOrderId(OrderId);
				
				//Check the valid of the Order------ 
				if(!isValidUpdate(OrderId)){
					delay();
					System.out.print("\nThis Order is already "+getStatusText(orderStatusArray[index])+"...You can not update this order....");
					L2:do{
						delay();
						System.out.print("\n\nDo you want to update another order details (Y/N): ");
						char op=input.next().charAt(0);
						delay();
						if(op=='Y'|op=='y'){
							continue L1;
						}else if(op=='N'|op=='n'){
							break L1; //return;
						}else{
							System.out.println("Wrong option/try again...");
							continue L2;
						}
					}while(true);
				}
				delay();
				double total=orderQtyArray[index]*BURGERVALUE;
				System.out.println();
				System.out.println("Order ID - "+orderIdArray[index]);
				System.out.println("Customer ID - "+customerIdArray[index]);
				System.out.println("Name - "+customerNameArray[index]);
				System.out.println("Quantity - "+orderQtyArray[index]);
				System.out.println("Order Value - "+total);
				System.out.println("Order Status - "+getStatusText(orderStatusArray[index]));
				
				System.out.println();
				System.out.println("What do you want update ? ");
				System.out.println("(01) Quantity");
				System.out.println("(02) Status");
				
				System.out.println();
				System.out.print("Enter Your option - ");
				delay();
				int upOp=input.nextInt();
				
				L2:do{
					if(upOp==1){
						//Update the quantity-----
						clearConsole();
						delay();
						System.out.println("Quantity Update");
						System.out.println("===============");
						System.out.println();
						System.out.println("Order ID - "+orderIdArray[index]);
						System.out.println("CustomerID - "+customerIdArray[index]);
						System.out.println("Name - "+customerNameArray[index]);
						System.out.println();
						System.out.print("Enter your quantity update value - ");
						int newQty=input.nextInt();
						delay();
						orderQtyArray[index]=newQty;
						
						double nTotal=orderQtyArray[index]*BURGERVALUE;
						System.out.println();
						System.out.println("\tUpdate order quantity successfully...");
						System.out.println();
						System.out.println("New Order quantity - "+orderQtyArray[index]);
						System.out.println("New Order Value - "+nTotal);
						System.out.println();
						L3:do{
							System.out.print("Do you want to update another details (Y/N) : ");
							char op=input.next().charAt(0);
							if(op=='Y'|op=='y'){
								continue L1;
							}else if(op=='N'|op=='n'){
								return;
							}else{
								System.out.println("Wrong option/try again...");
								continue L3;
							}
						}while(true);
						
					}else if(upOp==2){
						//Update the status-----
						clearConsole();
						delay();
						System.out.println("Status Update");
						System.out.println("=============");
						System.out.println();
						System.out.println("\t(0)Cancel");
						System.out.println("\t(1)Preparing");
						System.out.println("\t(2)Delivered");
						System.out.println();
						System.out.print("Enter new order status -");
						int nStatus=input.nextInt();
						delay();
						
						System.out.println("Update order status successfully...");
						System.out.println();
						if(nStatus==0){
							delay();
							orderStatusArray[index]=CANCEL;
						System.out.println("New Order Status - "+getStatusText(orderStatusArray[index]));
						System.out.println();
						}
						if(nStatus==1){
							delay();
							orderStatusArray[index]=PREPARING;
						System.out.println("New Order Status - "+getStatusText(orderStatusArray[index]));
						System.out.println();
						}
						if(nStatus==2){
							delay();
							orderStatusArray[index]=DELIVERED;
						System.out.println("New Order Status - "+getStatusText(orderStatusArray[index]));
						System.out.println();
						}
						L3:do{
							System.out.print("Do you want to update another details (Y/N) : ");
							char op=input.next().charAt(0);
							delay();
							if(op=='Y'|op=='y'){
								continue L1;
							}else if(op=='N'|op=='n'){
								return;
							}else{
								System.out.println("Wrong option/try again...");
								continue L3;
							}
						}while(true);
					}else{
						System.out.println("Wrong option/try again...");
					}
				}while(true);
			}while(true);
		}
	
		public static void printViewOrders(int byStatus){
			Scanner input=new Scanner(System.in);
			boolean f=false;
			
			L1:do{
			clearConsole();
			System.out.println("------------------------------------------------------------------");	
			System.out.println("Order ID \tCustomerID \tName \tQuantity \tOrderValue");
			System.out.println("------------------------------------------------------------------");
				for (int i = 0; i <orderStatusArray.length; i++){
					if(orderStatusArray[i]==byStatus){
					f=true;
					double total=(double)orderQtyArray[i]*BURGERVALUE;
					System.out.println(orderIdArray[i]+"\t\t"+customerIdArray[i]+"\t"+customerNameArray[i]+"\t"+orderQtyArray[i]+"\t\t"+total);
					System.out.println("------------------------------------------------------------------");
					}
				}
				
				System.out.println();
				System.out.print("\nDo you want to goto the home page (Y/N) : ");
				char op=input.next().charAt(0);
				delay();
				if(op=='Y'|op=='y'){
					homepage();
				}else if(op=='N'|op=='n'){
					continue L1;
				}else{
					System.out.println("\tInvalid option/ try again...");
					break;
				}
				
			}while(true);
		}
	
		public static boolean isValidCutomerId(String custId){
			if(custId.length()!=10){
				return false;
			}
			if(custId.charAt(0)!='0'){
				return false;
			}
			for (int i = 0; i <custId.length(); i++){
				if(custId.charAt(i)<48 || custId.charAt(i)>57){
					return false;
				}
			}
			return true;	
		}
		
		public static void extendArrays(){
			int size=customerIdArray.length;
			
			String[] tempOrderIdArray=new String[size+1];
			String[] tempCustomerNameArray=new String[size+1];
			String[] tempCustomerIdArray=new String[size+1];
			int[] tempOrderQtyArray=new int[size+1];
			int[] tempOrderStatusArray=new int[size+1];
			
			for (int i = 0; i <size; i++){
				tempOrderIdArray[i]=orderIdArray[i];
				tempCustomerNameArray[i]=customerNameArray[i];
				tempCustomerIdArray[i]=customerIdArray[i];
				tempOrderQtyArray[i]=orderQtyArray[i];
				tempOrderStatusArray[i]=orderStatusArray[i];
			}
			orderIdArray = tempOrderIdArray;
			customerNameArray = tempCustomerNameArray;
			customerIdArray = tempCustomerIdArray;
			orderQtyArray = tempOrderQtyArray;
			orderStatusArray = tempOrderStatusArray;
		}
	
		public static String generateOrderId(){
			if(orderIdArray.length<=0){
				return "B0001";
			}
			String lastOrderId=orderIdArray[orderIdArray.length-1];
			int orderIdNumber=Integer.parseInt(lastOrderId.substring(1));
			String newOrderId=String.format("B%04d",orderIdNumber+1);
			return newOrderId;
		}
	
		public static int indexOfCustomerId(String custId){
			for (int i = 0; i < customerIdArray.length; i++){
				if(customerIdArray[i].equalsIgnoreCase(custId)){
					return i; 
				}
			}
			return -1;	
		}
	
		public static int indexOfOrderId(String orderId){
			for (int i = 0; i < orderIdArray.length; i++){
				if(orderIdArray[i].equalsIgnoreCase(orderId)){
					return i; 
				}
			}
			return -1;	
		}
		
		public static int indexOfOrderStatus(String orderStatus){
			for (int i = 0; i < orderStatusArray.length; i++){
				if(orderIdArray[i].equalsIgnoreCase(orderStatus)){
					return i; 
				}
			}
			return -1;	
		}
		
		public static String getStatusText(int status){
			switch(status){
				case PREPARING: return "Preparing";
				case DELIVERED: return "Delivered";
				case CANCEL:    return "Cancelled";
				default:        return "Preparing";
			}
		}	

		public static boolean isValidUpdate(String orderId){
				for (int i = 0; i <orderStatusArray.length; i++){
				if(orderIdArray[i].equalsIgnoreCase(orderId)){
						if(orderStatusArray[i]==1 || orderStatusArray[i]==2){
							return false;
						}else{
							return true;	
						}
					}	
				}
				return false;
			}
			
		public static boolean search(String[] ar, String custId){
			for (int i = 0; i < ar.length; i++){
				if(ar[i].equalsIgnoreCase(custId)){
					return true;
				}
			}
			return false;	
		}
	
		public static void exit(){
			delay(); 
			clearConsole(); 
			System.out.println("\n\t\tYou left the program...\n"); 
			System.exit(0); 
		} 	
		
		public static void clearConsole(){
			try{
				final String os=System.getProperty("os.name");
				if(os.contains("Windows")){
					new ProcessBuilder("cmd","/c","cls").inheritIO().start().waitFor();
				}else{
					System.out.print("\033[H\033[2J");
					System.out.flush();
				}
			}catch(final Exception e){
				e.printStackTrace();
				//Handle any exceptions.
			}	
		}
		
		public static void delay(){
			try{Thread.sleep(1000);}catch(Exception ex){}
		}
	}
