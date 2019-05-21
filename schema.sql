show databases;
create database classicstore;
use classicstore;

show tables;

create table employee(eid int primary key auto_increment,
					  firstname varchar(20),
                      lastname varchar(20),
                      passwd varchar(32),
                      joptitle varchar(20),
                      address varchar(50),
                      phone int,
                      Exist int);

create table customer(cid int primary key auto_increment,
					  firstname varchar(20),
                      lastname varchar(20),
                      address varchar(50),
                      crank varchar(3),
                      Exist int);
                      
create table supplier(sid int primary key auto_increment,
					  firstname varchar(20),
                      lastname varchar(20),
                      phone int,
                      Exist int);


create table product(barcode int primary key,
					 size varchar(10),
                     brand varchar(20),
                     price int,
                     quantity int,
                     productType varchar(20),
                     Exist int);

create table allProducts(barcode int primary key,
						 size varchar(10),
						 brand varchar(20),
						 productType varchar(20),
                         Exist int);

create table store(storeAddress varchar(50) primary key);


create table orders(osid int primary key auto_increment,
					dayorder varchar(20),
                    eid int,
                    cid int,
                    foreign key(cid) references customer(cid),
                    foreign key(eid) references employee(eid));
                    
                    
create table invoices(isid int primary key auto_increment,
					  daysell varchar(20),
                      osid int,
                      price int,
                      foreign key(osid) references orders(osid));
				
create table detailss(did int primary key auto_increment,
					  osid int,
                      barcode int,
                      quantitySoled int,
                      foreign key(osid) references orders(osid),
                      foreign key(barcode) references product(barcode));
                      


                                
create table orderb(obid int primary key auto_increment,
					dayorder varchar(20),
                    eid int ,
                    sid int,
                    foreign key(sid) references supplier(sid),
                    foreign key(eid) references employee(eid));
                   
create table invoiceb(ibid int primary key auto_increment,
					  daybuy varchar(20),
                      obid int,
                      price int,
                      foreign key(obid) references orderb(obid));
                      
create table detailsb(did int primary key auto_increment,
					  obid int,
                      barcode int,
                      quantityBought int,
                      foreign key(obid) references orderb(obid),
                      foreign key(barcode) references allProducts(barcode));
                


create table supplierhasproduct(sid int,
								barcode int,
                                price int,
                                foreign key(sid) references supplier(sid),
                                foreign key(barcode) references allProducts(barcode),
                                primary key(sid,barcode));

insert into employee values (1,'mohammad','bajja','1','admin','rammallah','235235',1);
select * from employee;
select * from customer;

select * from supplier;
select * from supplierhasproduct;
select * from product;
