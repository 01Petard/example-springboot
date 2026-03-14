package com.example.constants;

import java.util.List;

/**
 * 业务相关常量
 *
 * @author zhaoweikang0818@airdoc.com
 * @since 2025/04/10
 */
public class BizConstants {

    /**
     * 分数类指标
     */
    public static final List<String> SCORE_KEYS = List.of(
            "stressResistance", "physicalPressure", "mentalPressure", "balance", "activity"
    );

    /**
     * 默认时区
     */
    public static final int DEFAULT_OFFSET_HOURS = 8;
    public static final String DEFAULT_TIMEZONE_STR = "UTC+8";

    /**
     * 相同faceId8小时数据做一致性
     */
    public static final Integer HRV_RECENT_HOUR = 8;

    /**
     * 相同faceId获取最新的2条数据
     */
    public static final Integer HRV_RECENT_ROW_LIMIT = 2;

    /**
     * 趋势分析相同faceId获取最新的4条数据
     */
    public static final Integer HRV_TREND_ANALYSIS_RECENT_ROW_LIMIT = 4;

    /**
     * 阿里云人脸识别置信度
     */
    public static final Float ALIYUN_FACE_CONFIDENCE = 67.87F;
    /**
     * 阿里云人脸质量分阈值
     */
    public static final Float ALIYUN_FACE_QUALITY_SCORE_THRESHOLD = 80F;
    /**
     * 对输入图像中多少个人脸进行检索比对，控制人脸样本列表个数
     */
    public static final Long ALIYUN_FACE_MAX_NUM = 1L;
    /**
     * 指标排序阈值的上下限值
     */
    public static final Integer RANK_SCORE_VPT_LOW = 25;
    public static final Integer RANK_SCORE_VPT_HIGH = 91;

    /**
     * 默认素材展示时长
     */
    public static final Integer MATERIAL_DEFAULT_DURATION = 3;

    /**
     * 评估faceId记录
     */
    public static final String ASSESSMENT_FACE_ZSET_KEY = "assessment:faces:{}:zset";
    /**
     * 评估faceId基准
     */
    public static final String ASSESSMENT_FACE_BASELINE_KEY = "assessment:faces:{}:baseline";

    /**
     * 毫米波云服务账号token
     */
    public static final String RF_AUTH_KEY = "rf:idToken:";

    /**
     * ==================== 任务队列相关常量 ====================
     */

    /**
     * 评估任务队列key（兼容现有功能）
     */
    public static final String ASSESSMENT_TASK_QUEUE_KEY = "task:queue:assessment";

    /**
     * PDF生成任务队列key
     */
    public static final String PDF_GENERATE_TASK_QUEUE_KEY = "task:queue:pdf-generate";

    /**
     * 推送报告任务队列key
     */
    public static final String PUSH_REPORT_TASK_QUEUE_KEY = "task:queue:push-report";

    /**
     * 评估流程任务队列key（支持多步骤pipeline）
     */
    public static final String ASSESSMENT_FLOW_TASK_QUEUE_KEY = "task:queue:assessment-flow";

    /**
     * 扣费任务队列key（标准化对接）
     */
    public static final String DEDUCT_FEE_TASK_QUEUE_KEY = "task:queue:deduct-fee";

    /**
     * 推送到微信任务队列key（标准化对接）
     */
    public static final String PUSH_REPORT_WECHAT_TASK_QUEUE_KEY = "task:queue:push-report-wechat";

    /**
     * Pipeline流程任务队列key（标准化对接）
     */
    public static final String PIPELINE_TASK_QUEUE_KEY = "task:queue:pipeline";


    private BizConstants() {
        throw new IllegalStateException("Utility class");
    }
}
