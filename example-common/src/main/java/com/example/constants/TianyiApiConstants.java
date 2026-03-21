package com.example.constants;

/**
 * 天翼云API接口
 * @author zexiao.huang
 * @since 2025/10/28 17:34
 */
public final class TianyiApiConstants {

    /**
     * 第一步：获取accessToken
     */
    public static final String ACCESS_TOKEN = "https://api.cloud.189.cn/newOpen/oauth2/accessToken.action";

    /**
     * 第二步：创建文件夹
     */
    public static final String CREATE_FOLDER = "https://api.cloud.189.cn/newOpen/file/createFolder.action";

    /**
     * 第三步：获取文件夹信息
     */
    public static final String GET_FOLDER_INFO = "https://api.cloud.189.cn/newOpen/file/getFolderInfo.action";

    /**
     * 第三步：初始化分片上传
     */
    public static final String INIT_MULTI_UPLOAD = "https://upload.cloud.189.cn/person/initMultiUploadV2";

    /**
     * 第四步：批量获取分片上传地址
     */
    public static final String GET_MULTI_UPLOAD_URLS = "https://upload.cloud.189.cn/person/getMultiUploadUrlsV2";

    /**
     * 第五步：上传分片
     */
    // 没有url，url从第四步获取

    /**
     * 第六步：获取分片上传状态
     */
    public static final String GET_UPLOADED_PARTS_INFO = "https://upload.cloud.189.cn/person/getUploadedPartsInfoV2";

    /**
     * 第七步：提交分片上传
     */
    public static final String COMMIT_MULTI_UPLOAD_FILE = "https://upload.cloud.189.cn/person/commitMultiUploadFileV2";




}
