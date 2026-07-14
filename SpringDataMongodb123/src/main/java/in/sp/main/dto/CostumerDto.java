package in.sp.main.dto;
/*this layer did not mapping with the database directly it is use if we want specific  data show to user
means if my class has user name email and password then i cant show password so i create another class which
is dto class that class has only username  and email and create all getters setters for ot and when i 
want show the gmail and the username then i copy the onlu username and gmail from my  odel layer
which is really connect with my data base  in our service we call the dto class and show the data
 in below see we create CostumerDto layer which Costumer specific  data provide
*/
public class CostumerDto {
private String id;
	private Integer custNo;
    private String name;
    private String city;
	public Integer getCustNo() {
		return custNo;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public void setCustNo(Integer custNo) {
		this.custNo = custNo;
	}
	public CostumerDto(String id, Integer custNo, String name, String city) {
		super();
		this.id = id;
		this.custNo = custNo;
		this.name = name;
		this.city = city;
	}
	public CostumerDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "CostumerDto [id=" + id + ", custNo=" + custNo + ", name=" + name + ", city=" + city + "]";
	}

}