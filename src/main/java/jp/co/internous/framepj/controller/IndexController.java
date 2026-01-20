package jp.co.internous.framepj.controller;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jp.co.internous.framepj.model.domain.MstCategory;
import jp.co.internous.framepj.model.domain.MstProduct;
import jp.co.internous.framepj.model.form.SearchForm;
import jp.co.internous.framepj.model.mapper.MstCategoryMapper;
import jp.co.internous.framepj.model.mapper.MstProductMapper;
import jp.co.internous.framepj.model.session.LoginSession;

/**
 * 商品検索に関する処理を行うコントローラー
 * @author インターノウス
 *
 */
@Controller
@RequestMapping("/frameweb")
public class IndexController {

	@Autowired
	private MstCategoryMapper categoryMapper;

	@Autowired
	private MstProductMapper productMapper;

	@Autowired
	private LoginSession loginSession;

	/**
	 * トップページを初期表示する。
	 * @param m 画面表示用オブジェクト
	 * @return トップページ
	 */
	@RequestMapping("/")
	public String index(Model m) {

        List<MstCategory> categories = categoryMapper.find();

        List<MstProduct> products = productMapper.find();

        if (!loginSession.isLoggedIn() && loginSession.getTmpUserId() == 0) {
            int tmpUserId = new Random().nextInt(900_000_000) + 100_000_000;
            loginSession.setTmpUserId(tmpUserId);
        }

        m.addAttribute("categories", categories);
        m.addAttribute("products", products);

        m.addAttribute("loginSession", loginSession);

        m.addAttribute("selected", 0);
        m.addAttribute("keywords", "");

        return "index";
    }

	/**
	 * 検索処理を行う
	 * @param f 検索用フォーム
	 * @param m 画面表示用オブジェクト
	 * @return トップページ
	 */
	@RequestMapping("/searchItem")
	public String searchItem(SearchForm f, Model m) {

		int category = (f == null) ? 0 : f.getCategory();
		String keywords = (f == null) ? "" : f.getKeywords();

		if (keywords == null) {
			keywords = "";
		}
		keywords = keywords.replace("　", " ");    
		keywords = keywords.trim();                
		keywords = keywords.replaceAll(" +", " "); 

		String[] keywordList;
		if (keywords.length() == 0) {
			keywordList = new String[0];
		} else {
			keywordList = keywords.split(" ");
		}

		List<MstProduct> products;
		boolean hasKeywords = keywordList.length > 0;

		if (category == 0 && !hasKeywords) {
			products = productMapper.find();
		} else if (category == 0 && hasKeywords) {
			products = productMapper.findByProductName(keywordList);
		} else {
			products = productMapper.findByCategoryAndProductName(category, keywordList);
		}

		List<MstCategory> categories = categoryMapper.find();

		m.addAttribute("selected", category);
		m.addAttribute("keywords", keywords);

		m.addAttribute("categories", categories);
		m.addAttribute("products", products);

		return "index";
	}
}
