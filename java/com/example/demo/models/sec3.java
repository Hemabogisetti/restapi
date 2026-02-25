package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class sec3 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title;
	private String src1;
	private String alt1;
	private String description1;
	private String src2;
	private String alt2;
	private String description2;
	private String src3;
	private String alt3;
	private String description3;
	private String src4;
	private String alt4;
	private String src5;
	private String alt5;
	private String src6;
	private String alt6;
	private String src7;
	private String alt7;
	private String src8;
	private String alt8;
	private String src9;
	private String alt9;
	private String src10;
	private String alt10;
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
	public String getSrc1() {
		return src1;
	}
	public void setSrc1(String src1) {
		this.src1 = src1;
	}
	public String getAlt1() {
		return alt1;
	}
	public void setAlt1(String alt1) {
		this.alt1 = alt1;
	}
	public String getDescription1() {
		return description1;
	}
	public void setDescription1(String description1) {
		this.description1 = description1;
	}
	public String getSrc2() {
		return src2;
	}
	public void setSrc2(String src2) {
		this.src2 = src2;
	}
	public String getAlt2() {
		return alt2;
	}
	public void setAlt2(String alt2) {
		this.alt2 = alt2;
	}
	public String getDescription2() {
		return description2;
	}
	public void setDescription2(String description2) {
		this.description2 = description2;
	}
	public String getSrc3() {
		return src3;
	}
	public void setSrc3(String src3) {
		this.src3 = src3;
	}
	public String getAlt3() {
		return alt3;
	}
	public void setAlt3(String alt3) {
		this.alt3 = alt3;
	}
	public String getDescription3() {
		return description3;
	}
	public void setDescription3(String description3) {
		this.description3 = description3;
	}
	public String getSrc4() {
		return src4;
	}
	public void setSrc4(String src4) {
		this.src4 = src4;
	}
	public String getAlt4() {
		return alt4;
	}
	public void setAlt4(String alt4) {
		this.alt4 = alt4;
	}
	public String getSrc5() {
		return src5;
	}
	public void setSrc5(String src5) {
		this.src5 = src5;
	}
	public String getAlt5() {
		return alt5;
	}
	public void setAlt5(String alt5) {
		this.alt5 = alt5;
	}
	public String getSrc6() {
		return src6;
	}
	public void setSrc6(String src6) {
		this.src6 = src6;
	}
	public String getAlt6() {
		return alt6;
	}
	public void setAlt6(String alt6) {
		this.alt6 = alt6;
	}
	public String getSrc7() {
		return src7;
	}
	public void setSrc7(String src7) {
		this.src7 = src7;
	}
	public String getAlt7() {
		return alt7;
	}
	public void setAlt7(String alt7) {
		this.alt7 = alt7;
	}
	public String getSrc8() {
		return src8;
	}
	public void setSrc8(String src8) {
		this.src8 = src8;
	}
	public String getAlt8() {
		return alt8;
	}
	public void setAlt8(String alt8) {
		this.alt8 = alt8;
	}
	public String getSrc9() {
		return src9;
	}
	public void setSrc9(String src9) {
		this.src9 = src9;
	}
	public String getAlt9() {
		return alt9;
	}
	public void setAlt9(String alt9) {
		this.alt9 = alt9;
	}
	public String getSrc10() {
		return src10;
	}
	public void setSrc10(String src10) {
		this.src10 = src10;
	}
	public String getAlt10() {
		return alt10;
	}
	public void setAlt10(String alt10) {
		this.alt10 = alt10;
	}
	public sec3(Integer id, String title, String src1, String alt1, String description1, String src2, String alt2,
			String description2, String src3, String alt3, String description3, String src4, String alt4, String src5,
			String alt5, String src6, String alt6, String src7, String alt7, String src8, String alt8, String src9,
			String alt9, String src10, String alt10) {
		super();
		this.id = id;
		this.title = title;
		this.src1 = src1;
		this.alt1 = alt1;
		this.description1 = description1;
		this.src2 = src2;
		this.alt2 = alt2;
		this.description2 = description2;
		this.src3 = src3;
		this.alt3 = alt3;
		this.description3 = description3;
		this.src4 = src4;
		this.alt4 = alt4;
		this.src5 = src5;
		this.alt5 = alt5;
		this.src6 = src6;
		this.alt6 = alt6;
		this.src7 = src7;
		this.alt7 = alt7;
		this.src8 = src8;
		this.alt8 = alt8;
		this.src9 = src9;
		this.alt9 = alt9;
		this.src10 = src10;
		this.alt10 = alt10;
	}
	public sec3() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
