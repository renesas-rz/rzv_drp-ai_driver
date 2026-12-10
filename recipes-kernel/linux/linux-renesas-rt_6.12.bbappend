#
# Copyright (C) 2026 Renesas Electronics, Co, Ltd.
#
DESCRIPTION = "DRP-AI Driver with kernel realtime"

FILESEXTRAPATHS:prepend := "${THISDIR}/linux-renesas/:"

# Remove a patch provided by the opencva recipe which can be covered by the patch of drpai
SRC_URI:remove:rzv2n-family = "file://0001-add-drp-property-to-devicetree-RZV2N.patch"

SRC_URI:append:rzv2n-family = "\
    file://0001-add-drpai-property-to-devicetree-RZV2N.patch \
"

# Remove a cpg patch provided by the codec or the opencva recipe
SRC_URI:remove:rzv2h-family = "file://0002-clk-renesas-r9a09g057-cpg-init-DRP-reset-RZV2H.patch"

SRC_URI:append:rzv2h-family = "\
    file://0001-add-drpai-property-to-devicetree-RZV2H.patch \
    file://0002-add-drp-drpai-reset-to-clk-renesas-r9a09g057-cpg-RZV2H.patch \
"

SRC_URI:append:smarc-rzv2l = "\
	file://0001-add-drpai-property-to-devicetree-RZV2L.patch \
	file://0003-WA-available-v4l2-memory-userptr-RZV2L.patch \
"
