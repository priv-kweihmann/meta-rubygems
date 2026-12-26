# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: patron"
DESCRIPTION = "Ruby HTTP client library based on libcurl"
HOMEPAGE = "https://github.com/toland/patron"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=0d7a84af80205b598ee5f47cab7eabb3"

EXTRA_DEPENDS:append = " \
    curl \
"
EXTRA_RDEPENDS:append = " "

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "e4d0c818cba1447fa8d31e1c1ce9a47b"
SRC_URI[sha256sum] = "96057ca927367f8a57ed47fd77e5ff399bb4ce664290152a9d148f7bf8aa50a4"

GEM_NAME = "patron"

inherit rubygems
inherit rubygentest
inherit pkgconfig

rubygems_do_compile:prepend() {
    # Something is wrong with the easy_config generated code
    # patch in a static number to circumvent the check
    sed -i 's#found_num = try_constant("LIBCURL_VERSION_NUM", "curl/curlver.h")#found_num = 0x099999#g' ${S}/ext/patron/extconf.rb
}

INSANE_SKIP:${PN} += "rpaths"

BBCLASSEXTEND = "native"
