package com.green.board.menus.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public class MenuMapper {
    void insertMenu(MenuDto menuDto);
    List<MenuDto> getMenuList();
    void deleteMenu(MenuDto menuDto);
    MenuDto getMenu(MenuDto menuDto);
    void updateMenu(MenuDto menuDto);
    void insertMenu2(MenuDto menuDto);
}
