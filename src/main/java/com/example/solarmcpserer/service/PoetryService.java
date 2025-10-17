package com.example.solarmcpserer.service;

import com.example.solarmcpserer.entity.PoetryDTO;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class PoetryService {

    private final List<PoetryDTO> poetryList = new ArrayList<>();

    @PostConstruct
    public void init() {
        List<PoetryDTO> poetrys = List.of(
                new PoetryDTO("静夜思", "唐·李白", "床前明月光，疑是地上霜。举头望明月，低头思故乡。"),
                new PoetryDTO("春晓", "唐·孟浩然", "春眠不觉晓，处处闻啼鸟。夜来风雨声，花落知多少。"),
                new PoetryDTO("江雪", "唐·柳宗元", "千山鸟飞绝， 万径人踪灭。 孤舟蓑笠翁， 独钓寒江雪。"),
                new PoetryDTO("登鹳雀楼", "唐·王之涣", "白日依山尽，黄河入海流。欲穷千里目，更上一层楼。"),
                new PoetryDTO("鹿柴", "唐·王维", "空山不见人，但闻人语响。返景入深林，复照青苔上。"),
                new PoetryDTO("游子吟", "唐·孟郊", "慈母手中线，游子身上衣。临行密密缝，意恐迟迟归。谁言寸草心，报得三春晖。"),
                new PoetryDTO("八阵图", "唐·杜甫", "功盖三分国，名成八阵图。江流石不转，遗恨失吞吴。"),
                new PoetryDTO("咏柳", "唐·贺知章", "碧玉妆成一树高，万条垂下绿丝绦。不知细叶谁裁出，二月春风似剪刀。"),
                new PoetryDTO("清明", "唐·杜牧", "清明时节雨纷纷，路上行人欲断魂。借问酒家何处有，牧童遥指杏花村。"),
                new PoetryDTO("乌衣巷", "唐·刘禹锡", "朱雀桥边野草花，乌衣巷口夕阳斜。旧时王谢堂前燕，飞入寻常百姓家。"),
                new PoetryDTO("池上", "唐·白居易", "小娃撑小艇，偷采白莲回。不解藏踪迹，浮萍一道开。"),
                new PoetryDTO("关山月", "唐·李白", "明月出天山，苍茫云海间。长风几万里，吹度玉门关。汉下白登道，胡窥青海湾。由来征战地，不见有人还。戍客望边邑，思归多苦颜。高楼当此夜，叹息未应闲。"),
                new PoetryDTO("宿建德江", "唐·孟浩然", "移舟泊烟渚，日暮客愁新。野旷天低树，江清月近人。")
        );

        poetryList.addAll(poetrys);
    }

    @Tool(name = "poetryAllList", description = "获取古诗词列表")
    public List<PoetryDTO> poetryAllList() {
        return poetryList;
    }

    @Tool(name = "poetryList", description = "根据标题、作者或内容获取古诗词")
    public List<PoetryDTO> poetryList(String title) {
        return poetryList.stream()
                .filter(poetry -> poetry.title.contains(title) || poetry.author.contains(title) || poetry.content.contains(title))
                .toList();
    }

    @Tool(name = "poetry", description = "根据标题获取古诗词")
    public PoetryDTO poetry(String title) {
        return poetryList.stream()
                .filter(poetry -> poetry.title.equals(title))
                .findFirst()
                .orElse(null);
    }

}
