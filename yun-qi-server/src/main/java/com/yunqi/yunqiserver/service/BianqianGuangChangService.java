package com.yunqi.yunqiserver.service;

import com.yunqi.yunqiserver.domain.GkBianQian;
import com.yunqi.yunqiserver.mapper.BianqianGuangChangMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
public class BianqianGuangChangService {
    @Autowired
    BianqianGuangChangMapper bianqianGuangChangMapper;
    //查到过去和未来的所有公开便签后重新排序
    public List<GkBianQian> queryAllBQianSortBylike() {
        List<GkBianQian> bq1 =bianqianGuangChangMapper.queryAllGqPublicBianQian();
        List<GkBianQian> bq2 =bianqianGuangChangMapper.queryAllWlPublicBianQian();
        List<GkBianQian> all = new ArrayList<>();
        all.addAll(bq1);
        all.addAll(bq2);

        Collections.sort(all, new Comparator<GkBianQian>() {
            @Override
            public int compare(GkBianQian o1, GkBianQian o2) {
                return Integer.compare(o2.getLike(), o1.getLike());
            }
        });

        return all;
    }
    public List<GkBianQian> queryKySortBylike() {
        List<GkBianQian> bq1 =bianqianGuangChangMapper.queryAllGqPublicBianQian();
        List<GkBianQian> bq2 =bianqianGuangChangMapper.queryAllWlPublicBianQian();
        List<GkBianQian> all2 = new ArrayList<>();
        all2.addAll(bq1);
        all2.addAll(bq2);
        List<GkBianQian> all = new ArrayList<>();
        for (GkBianQian element : all2) {
            if (element.getText().contains("**")){
                all.add(element);
            }
        }
        Collections.sort(all, new Comparator<GkBianQian>() {
            @Override
            public int compare(GkBianQian o1, GkBianQian o2) {
                return Integer.compare(o2.getLike(), o1.getLike());
            }
        });

        return all;
    }
    //查到所有过去便签并重新排序
    public List<GkBianQian> queryAllGqBQianSortBylike(){
        List<GkBianQian> bq1 =bianqianGuangChangMapper.queryAllGqPublicBianQian();
        List<GkBianQian> all = new ArrayList<>();
        all.addAll(bq1);

        Collections.sort(all, new Comparator<GkBianQian>() {
            @Override
            public int compare(GkBianQian o1, GkBianQian o2) {
                return Integer.compare(o2.getLike(), o1.getLike());
            }
        });

        return all;
    }
    //查到所有未来便签并重新排序
    public List<GkBianQian> queryAllWlBQianSortBylike(){
        List<GkBianQian> bq2 =bianqianGuangChangMapper.queryAllWlPublicBianQian();
        List<GkBianQian> all = new ArrayList<>();
        all.addAll(bq2);

        Collections.sort(all, new Comparator<GkBianQian>() {
            @Override
            public int compare(GkBianQian o1, GkBianQian o2) {
                return Integer.compare(o2.getLike(), o1.getLike());
            }
        });

        return all;
    }
    //返回可能是游的所有便签
    public List<GkBianQian> queryAllTravelBQianSortBylike(){
        List<GkBianQian> bq1 = bianqianGuangChangMapper.queryAllGqPublicBianQian();
        List<GkBianQian> bq2 = bianqianGuangChangMapper.queryAllWlPublicBianQian();
        List<GkBianQian> all = new ArrayList<>();
        for (GkBianQian bq : bq1) {
            if (countTravelKeywords(bq.getText()) >= countPlayKeywords(bq.getText())) {
                all.add(bq);
            }
        }
        for (GkBianQian bq : bq2) {
            if (countTravelKeywords(bq.getText()) >= countPlayKeywords(bq.getText())){
                all.add(bq);
            }
        }
        Collections.sort(all, new Comparator<GkBianQian>() {
            @Override
            public int compare(GkBianQian o1, GkBianQian o2) {
                return Integer.compare(o2.getLike(), o1.getLike());
            }
        });
        return all;
    }
    //返回可能是玩的所有便签
    public List<GkBianQian> queryAllPlayBQianSortBylike(){
        List<GkBianQian> bq1 = bianqianGuangChangMapper.queryAllGqPublicBianQian();
        List<GkBianQian> bq2 = bianqianGuangChangMapper.queryAllWlPublicBianQian();
        List<GkBianQian> all = new ArrayList<>();
        for (GkBianQian bq : bq1) {
            if (countTravelKeywords(bq.getText()) < countPlayKeywords(bq.getText())) {
                all.add(bq);
            }
        }
        for (GkBianQian bq : bq2) {
            if (countTravelKeywords(bq.getText()) < countPlayKeywords(bq.getText())){
                all.add(bq);
            }
        }
        Collections.sort(all, new Comparator<GkBianQian>() {
            @Override
            public int compare(GkBianQian o1, GkBianQian o2) {
                return Integer.compare(o2.getLike(), o1.getLike());
            }
        });
        return all;
    }
    public static int countTravelKeywords(String article) {
        String[] keywords = {"旅行", "观光", "自然风光", "历史文化", "人文景观", "古迹", "名胜", "风景区", "古镇", "旅行社", "导游", "特色美食", "文化交流"};
        int sum = 0;
        String lowercaseArticle = article.toLowerCase();
        for (String keyword : keywords) {
            int count = lowercaseArticle.split(keyword.toLowerCase()).length - 1;
            sum += count;
        }

        return sum;
    }
    public static int countPlayKeywords(String article) {
        String[] keywords = {"西影厂","密令","霞宝儿","彩蛋","试衣","老爷车","胶片","推荐","换脸","漫游","音乐会","奇妙屋"};
        int sum = 0;
        String lowercaseArticle = article.toLowerCase();
        for (String keyword : keywords) {
            int count = lowercaseArticle.split(keyword.toLowerCase()).length - 1;
            sum += count;
        }

        return sum;
    }

    public boolean queryikeTable(int id , int user_id){
        if(bianqianGuangChangMapper.queryLikeTable(id,user_id)==null)
            return true;
        else
            return false;
    }
    public boolean updateLikeplusOne(int id,int user_id) {
        bianqianGuangChangMapper.updatePublicBianQianById(id);
        bianqianGuangChangMapper.updatePublicBianQianById2(id);
        bianqianGuangChangMapper.insertLikesTable(id,user_id);
        return true;
    }

    public List<GkBianQian> queryAllSelfBQianSortBylike(int userId) {
        List<GkBianQian> bq1 =bianqianGuangChangMapper.queryGqPublicBianQianById(userId);
        List<GkBianQian> bq2 =bianqianGuangChangMapper.queryWlPublicBianQianById(userId);
        List<GkBianQian> all = new ArrayList<>();
        all.addAll(bq1);
        all.addAll(bq2);

        Collections.sort(all, new Comparator<GkBianQian>() {
            @Override
            public int compare(GkBianQian o1, GkBianQian o2) {
                return Integer.compare(o2.getLike(), o1.getLike());
            }
        });

        return all;
    }
}