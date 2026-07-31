package cn.itFang.service.system;

import com.github.pagehelper.PageInfo;
import pojo.system.SysComment;
import vo.system.SysCommentVo;

public interface SysCommentService {

    PageInfo<SysCommentVo> findByPage(Integer pageNum, Integer pageSize, String keyword, Integer status, Long postId);

    SysComment findById(Long id);

    void createComment(SysComment sysComment);

    void updateComment(SysComment sysComment);

    void updateStatus(Long id, Integer status);

    void deleteById(Long id);
}
