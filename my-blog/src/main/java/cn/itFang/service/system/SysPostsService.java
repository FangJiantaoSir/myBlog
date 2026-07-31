package cn.itFang.service.system;

import com.github.pagehelper.PageInfo;
import pojo.system.SysPost;
import vo.system.SysPostVo;

public interface SysPostsService {
    void updateByIdForPublish(Integer id , Integer isPublished ) ;

    PageInfo<SysPostVo> findByPage(Integer pageNum, Integer pageSize, String keyword, Integer isPublished, Integer isFeatured, String orderBy);

    void updateByIdForFeatured(Integer id, Integer isFeatured);

    SysPost findById(Long id);

    void createPost(SysPost sysPost);

    void deletePost(Integer id);

    void updatePost(Integer id, SysPost sysPost);
}
