package in.sp.main.dto;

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