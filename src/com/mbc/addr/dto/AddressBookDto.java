package com.mbc.addr.dto;

public class AddressBookDto {

	//column
	private String name;
	private int age;
	private String add;
	private String phnum;
	private String memo;
	
	public AddressBookDto() {
		
	}
	
	public AddressBookDto(String name, int age, String phnum, String add, String memo) {
		this.name = name;
		this.age = age;
		this.add = add;
		this.phnum = phnum;
		this.memo = memo;
	}
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getAdd() {
		return add;
	}
	public void setAdd(String add) {
		this.add = add;
	}
	public String getPhnum() {
		return phnum;
	}
	public void setPhnum(String phnum) {
		this.phnum = phnum;
	}
	public String getMemo() {
		return memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}
	
	
	
	@Override
	public String toString() {
		return "AddressBookDto [name=" + name + ", age=" + age + ", add=" + add + ", phnum=" + phnum + ", memo=" + memo
				+ "]";
	}
	
	
	
	
	
}
