import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "OkuToon"
    versionCode = 5
    contentWarning = ContentWarning.MIXED

    source {
        lang = "tr"
        baseUrl = "https://cm9wtk.okutoon.social"
    }

    deeplink {
        host("cm9wtk.okutoon.social")
        host("okutoon.net")
        host("www.okutoon.net")
        host("okutoon.com")
        path("/..*")
    }
}
