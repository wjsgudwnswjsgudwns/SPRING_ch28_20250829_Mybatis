package com.jhj.MybatisTest.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.jhj.MybatisTest.dto.BoardDto;

public interface IDao {
	
	// 모든 글 리스트 불러오기
	public List<BoardDto> boardlistDao();

	
	// 게시판 글쓰기 
	public void boardWriteDao(String btitle, String bcontent, String bname);
	
	// 게시판 글쓰기 2
	public void boardWriteDao2(@Param("btitle") String btitle,@Param("bcontent") String bcontent,@Param("bname") String bname);
	
	// 게시판 삭제 
	public int boardDeleteDao(int bnum);
	
	// 게시판 글 갯수 
	public int boardCountDao();
	
	// 게시판 글 보기 
	public BoardDto contentViewDao(int bnum);
	
	// 게시판 글 수정
	public int contentUpdateDao(String btitle, String bcontent, String bname, int bnum);
}
