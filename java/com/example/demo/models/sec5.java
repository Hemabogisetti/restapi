package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class sec5 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title;
	private String alt1;
	private String src1;
	private String title1;
	private String description1;
	private String alt2;
	private String src2;
	private String title2;
	private String description2;
	private String alt3;
	private String src3;
	private String title3;
	private String description3;
	private String alt4;
	private String src4;
	private String title4;
	private String description4;
	private String alt5;
	private String src5;
	private String title5;
	private String description5;
	private String alt6;
	private String src6;
	private String title6;
	private String description6;
	private String button1;
	private String button2;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAlt1() {
		return alt1;
	}
	public void setAlt1(String alt1) {
		this.alt1 = alt1;
	}
	public String getSrc1() {
		return src1;
	}
	public void setSrc1(String src1) {
		this.src1 = src1;
	}
	public String getTitle1() {
		return title1;
	}
	public void setTitle1(String title1) {
		this.title1 = title1;
	}
	public String getDescription1() {
		return description1;
	}
	public void setDescription1(String description1) {
		this.description1 = description1;
	}
	public String getAlt2() {
		return alt2;
	}
	public void setAlt2(String alt2) {
		this.alt2 = alt2;
	}
	public String getSrc2() {
		return src2;
	}
	public void setSrc2(String src2) {
		this.src2 = src2;
	}
	public String getTitle2() {
		return title2;
	}
	public void setTitle2(String title2) {
		this.title2 = title2;
	}
	public String getDescription2() {
		return description2;
	}
	public void setDescription2(String description2) {
		this.description2 = description2;
	}
	public String getAlt3() {
		return alt3;
	}
	public void setAlt3(String alt3) {
		this.alt3 = alt3;
	}
	public String getSrc3() {
		return src3;
	}
	public void setSrc3(String src3) {
		this.src3 = src3;
	}
	public String getTitle3() {
		return title3;
	}
	public void setTitle3(String title3) {
		this.title3 = title3;
	}
	public String getDescription3() {
		return description3;
	}
	public void setDescription3(String description3) {
		this.description3 = description3;
	}
	public String getAlt4() {
		return alt4;
	}
	public void setAlt4(String alt4) {
		this.alt4 = alt4;
	}
	public String getSrc4() {
		return src4;
	}
	public void setSrc4(String src4) {
		this.src4 = src4;
	}
	public String getTitle4() {
		return title4;
	}
	public void setTitle4(String title4) {
		this.title4 = title4;
	}
	public String getDescription4() {
		return description4;
	}
	public void setDescription4(String description4) {
		this.description4 = description4;
	}
	public String getAlt5() {
		return alt5;
	}
	public void setAlt5(String alt5) {
		this.alt5 = alt5;
	}
	public String getSrc5() {
		return src5;
	}
	public void setSrc5(String src5) {
		this.src5 = src5;
	}
	public String getTitle5() {
		return title5;
	}
	public void setTitle5(String title5) {
		this.title5 = title5;
	}
	public String getDescription5() {
		return description5;
	}
	public void setDescription5(String description5) {
		this.description5 = description5;
	}
	public String getAlt6() {
		return alt6;
	}
	public void setAlt6(String alt6) {
		this.alt6 = alt6;
	}
	public String getSrc6() {
		return src6;
	}
	public void setSrc6(String src6) {
		this.src6 = src6;
	}
	public String getTitle6() {
		return title6;
	}
	public void setTitle6(String title6) {
		this.title6 = title6;
	}
	public String getDescription6() {
		return description6;
	}
	public void setDescription6(String description6) {
		this.description6 = description6;
	}
	public String getButton1() {
		return button1;
	}
	public void setButton1(String button1) {
		this.button1 = button1;
	}
	public String getButton2() {
		return button2;
	}
	public void setButton2(String button2) {
		this.button2 = button2;
	}
	public sec5(Integer id, String title, String alt1, String src1, String title1, String description1, String alt2,
			String src2, String title2, String description2, String alt3, String src3, String title3,
			String description3, String alt4, String src4, String title4, String description4, String alt5, String src5,
			String title5, String description5, String alt6, String src6, String title6, String description6,
			String button1, String button2) {
		super();
		this.id = id;
		this.title = title;
		this.alt1 = alt1;
		this.src1 = src1;
		this.title1 = title1;
		this.description1 = description1;
		this.alt2 = alt2;
		this.src2 = src2;
		this.title2 = title2;
		this.description2 = description2;
		this.alt3 = alt3;
		this.src3 = src3;
		this.title3 = title3;
		this.description3 = description3;
		this.alt4 = alt4;
		this.src4 = src4;
		this.title4 = title4;
		this.description4 = description4;
		this.alt5 = alt5;
		this.src5 = src5;
		this.title5 = title5;
		this.description5 = description5;
		this.alt6 = alt6;
		this.src6 = src6;
		this.title6 = title6;
		this.description6 = description6;
		this.button1 = button1;
		this.button2 = button2;
	}
	public sec5() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
