package com.example.demo.models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class footer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title1;
	private String src1;
	private String alt1;
	private String src2;
	private String alt2;
	private String src3;
	private String alt3;
	private String des1;
	private String button1;
	private String title2;
	private String iphone;
	private String android;
	private String help;
	private String about;
	private String insight;
	private String title3;
	private String des2;
	private String button2;
	private String src4;
	private String alt4;
	private String des3;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getTitle1() {
		return title1;
	}
	public void setTitle1(String title1) {
		this.title1 = title1;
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
	public String getDes1() {
		return des1;
	}
	public void setDes1(String des1) {
		this.des1 = des1;
	}
	public String getButton1() {
		return button1;
	}
	public void setButton1(String button1) {
		this.button1 = button1;
	}
	public String getTitle2() {
		return title2;
	}
	public void setTitle2(String title2) {
		this.title2 = title2;
	}
	public String getIphone() {
		return iphone;
	}
	public void setIphone(String iphone) {
		this.iphone = iphone;
	}
	public String getAndroid() {
		return android;
	}
	public void setAndroid(String android) {
		this.android = android;
	}
	public String getHelp() {
		return help;
	}
	public void setHelp(String help) {
		this.help = help;
	}
	public String getAbout() {
		return about;
	}
	public void setAbout(String about) {
		this.about = about;
	}
	public String getInsight() {
		return insight;
	}
	public void setInsight(String insight) {
		this.insight = insight;
	}
	public String getTitle3() {
		return title3;
	}
	public void setTitle3(String title3) {
		this.title3 = title3;
	}
	public String getDes2() {
		return des2;
	}
	public void setDes2(String des2) {
		this.des2 = des2;
	}
	public String getButton2() {
		return button2;
	}
	public void setButton2(String button2) {
		this.button2 = button2;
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
	public String getDes3() {
		return des3;
	}
	public void setDes3(String des3) {
		this.des3 = des3;
	}
	public footer(Integer id, String title1, String src1, String alt1, String src2, String alt2, String src3,
			String alt3, String des1, String button1, String title2, String iphone, String android, String help,
			String about, String insight, String title3, String des2, String button2, String src4, String alt4,
			String des3) {
		super();
		this.id = id;
		this.title1 = title1;
		this.src1 = src1;
		this.alt1 = alt1;
		this.src2 = src2;
		this.alt2 = alt2;
		this.src3 = src3;
		this.alt3 = alt3;
		this.des1 = des1;
		this.button1 = button1;
		this.title2 = title2;
		this.iphone = iphone;
		this.android = android;
		this.help = help;
		this.about = about;
		this.insight = insight;
		this.title3 = title3;
		this.des2 = des2;
		this.button2 = button2;
		this.src4 = src4;
		this.alt4 = alt4;
		this.des3 = des3;
	}
	public footer() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
