package jmu.hxq.mcms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.dto.PasswordDTO;
import jmu.hxq.mcms.entity.Club;
import jmu.hxq.mcms.service.ClubService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

/**
 * 学生社团管理控制器
 */
@RestController
@RequestMapping("/club")
public class ClubController {

    private static final Logger log = LoggerFactory.getLogger(ClubController.class);

    @Autowired
    private ClubService clubService;

    @GetMapping("/page")
    public Result<IPage<Club>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                    @RequestParam(defaultValue = "10") Integer pageSize,
                                    @RequestParam(required = false) String keyword) {
        return Result.success(clubService.pageQuery(pageNum, pageSize, keyword));
    }

    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(clubService.listAll());
    }

    @GetMapping("/{id}")
    public Result<Club> getById(@PathVariable Integer id) {
        return Result.success(clubService.getById(id));
    }

    @PostMapping
    public Result<?> add(@RequestBody Club club) {
        clubService.add(club);
        return Result.success("新增社团成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody Club club) {
        clubService.update(club);
        return Result.success("更新社团成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        clubService.delete(id);
        return Result.success("删除社团成功");
    }

    @PutMapping("/password")
    public Result<?> updatePassword(@Valid @RequestBody PasswordDTO passwordDTO,
                                    HttpServletRequest request) {
        Integer userId = (Integer) request.getAttribute("userId");
        clubService.updatePassword(userId, passwordDTO.getOldPassword(), passwordDTO.getNewPassword());
        return Result.success("密码修改成功");
    }
}
