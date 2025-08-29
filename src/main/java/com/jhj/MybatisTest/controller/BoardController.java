package com.jhj.MybatisTest.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.jhj.MybatisTest.dao.IDao;
import com.jhj.MybatisTest.dto.BoardDto;

@Controller
public class BoardController {

	@Autowired
	private SqlSession sqlSession; // DI 의존성 자동 주입
	
	@RequestMapping (value = "/boardlist")
	public String boardlist(HttpServletRequest request,Model model) {
		IDao idao = sqlSession.getMapper(IDao.class);
		List<BoardDto> boardDtos = idao.boardlistDao();
		model.addAttribute("boardDtos", boardDtos);
		
		int bcount = idao.boardCountDao();
		model.addAttribute("bcount", bcount);
		
		return "boardlist";
	}
	
	@RequestMapping (value = "/boardWrite")
	public String boardWrite(HttpServletRequest request,Model model) {
		
		return "boardWrite";
	}
	
	@RequestMapping (value = "/boardWriteOk")
	public String boardWriteOk(HttpServletRequest request,Model model) {
		String btitle = request.getParameter("btitle");
		String bname = request.getParameter("bname");
		String bcontent = request.getParameter("bcontent");
		
		IDao idao = sqlSession.getMapper(IDao.class);
		idao.boardWriteDao(btitle,bcontent,bname);
		
		return "redirect:boardlist";
	}
	
	@RequestMapping (value = "/deleteForm")
	public String deleteForm(HttpServletRequest request,Model model) {
		
		return "deleteForm";
	}
	
	@RequestMapping (value = "/deleteOk")
	public String deleteOk(HttpServletRequest request,Model model) {
		int bnum = Integer.parseInt(request.getParameter("bnum"));
		
		IDao idao = sqlSession.getMapper(IDao.class);
		int result = idao.boardDeleteDao(bnum);
		System.out.println(result);
		
		if(result == 0) {
			model.addAttribute("error", "Yes");
			return "deleteForm";
		}
		
		return "redirect:boardlist";
	}
	
	@RequestMapping (value = "/content_view")
	public String content_view(HttpServletRequest request,Model model) {
		int bnum = Integer.parseInt(request.getParameter("bnum"));
		
		IDao idao = sqlSession.getMapper(IDao.class);
		BoardDto boardDto = idao.contentViewDao(bnum);
		
		model.addAttribute("boardDto", boardDto);
		
		return "contentView";
	}
	
	@RequestMapping (value = "/content_modify")
	public String content_modify(HttpServletRequest request,Model model) {
		int bnum = Integer.parseInt(request.getParameter("bnum"));
		IDao idao = sqlSession.getMapper(IDao.class);
		BoardDto boardDto = idao.contentViewDao(bnum);
		
		model.addAttribute("boardDto", boardDto);
		
		return "contentModify";
	}
	
	@RequestMapping (value = "/contentModifyOk")
	public String contentModifyOk(HttpServletRequest request,Model model) {
		int bnum = Integer.parseInt(request.getParameter("bnum"));
		String btitle = request.getParameter("btitle");
		String bname = request.getParameter("bname");
		String bcontent = request.getParameter("bcontent");
		
		IDao idao = sqlSession.getMapper(IDao.class);
		int result = idao.contentUpdateDao(btitle, bcontent, bname, bnum);
		if( result == 0 ) {
			model.addAttribute("error", "Yes");
			return "redirect:content_modify?bnum=" + bnum;
		}
		
		
		return "redirect:content_view?bnum=" + bnum;
	}
	
}
