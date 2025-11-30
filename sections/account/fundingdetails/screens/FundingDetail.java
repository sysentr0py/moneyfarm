package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsItem.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "Item", "PensionItem", "Title", "InfoCard", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail$InfoCard;", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail$Item;", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail$PensionItem;", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail$Title;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class FundingDetail {
    public static final int $stable = 0;
    private final String id;

    public /* synthetic */ FundingDetail(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* compiled from: FundingDetailsItem.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B³\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010>\u001a\u00020\u0017HÆ\u0003J¹\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010@\u001a\u00020\u00172\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006F"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail$Item;", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;", "id", "", "testTagId", "header", "tag", "Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;", "title", "titleSuffix1", "titleSuffix2", "subTitle", "description", "descriptionSuffix", "footerStart", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterStart;", "footerEnd", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterEnd;", "link", "Lcom/moneyfarm/sections/account/fundingdetails/screens/LinkData;", "alert", "Lcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;", "makeItShimmer", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterStart;Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterEnd;Lcom/moneyfarm/sections/account/fundingdetails/screens/LinkData;Lcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;Z)V", "getId", "()Ljava/lang/String;", "getTestTagId", "getHeader", "getTag", "()Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;", "getTitle", "getTitleSuffix1", "getTitleSuffix2", "getSubTitle", "getDescription", "getDescriptionSuffix", "getFooterStart", "()Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterStart;", "getFooterEnd", "()Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterEnd;", "getLink", "()Lcom/moneyfarm/sections/account/fundingdetails/screens/LinkData;", "getAlert", "()Lcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;", "getMakeItShimmer", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Item extends FundingDetail {
        public static final int $stable = 8;
        private final AlertData alert;
        private final String description;
        private final String descriptionSuffix;
        private final FooterEnd footerEnd;
        private final FooterStart footerStart;
        private final String header;
        private final String id;
        private final LinkData link;
        private final boolean makeItShimmer;
        private final String subTitle;
        private final TagData tag;
        private final String testTagId;
        private final String title;
        private final String titleSuffix1;
        private final String titleSuffix2;

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component10, reason: from getter */
        public final String getDescriptionSuffix() {
            return this.descriptionSuffix;
        }

        /* renamed from: component11, reason: from getter */
        public final FooterStart getFooterStart() {
            return this.footerStart;
        }

        /* renamed from: component12, reason: from getter */
        public final FooterEnd getFooterEnd() {
            return this.footerEnd;
        }

        /* renamed from: component13, reason: from getter */
        public final LinkData getLink() {
            return this.link;
        }

        /* renamed from: component14, reason: from getter */
        public final AlertData getAlert() {
            return this.alert;
        }

        /* renamed from: component15, reason: from getter */
        public final boolean getMakeItShimmer() {
            return this.makeItShimmer;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTestTagId() {
            return this.testTagId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: component4, reason: from getter */
        public final TagData getTag() {
            return this.tag;
        }

        /* renamed from: component5, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component6, reason: from getter */
        public final String getTitleSuffix1() {
            return this.titleSuffix1;
        }

        /* renamed from: component7, reason: from getter */
        public final String getTitleSuffix2() {
            return this.titleSuffix2;
        }

        /* renamed from: component8, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        /* renamed from: component9, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final Item copy(String id, String testTagId, String header, TagData tag, String title, String titleSuffix1, String titleSuffix2, String subTitle, String description, String descriptionSuffix, FooterStart footerStart, FooterEnd footerEnd, LinkData link, AlertData alert, boolean makeItShimmer) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Item(id, testTagId, header, tag, title, titleSuffix1, titleSuffix2, subTitle, description, descriptionSuffix, footerStart, footerEnd, link, alert, makeItShimmer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.id, item.id) && Intrinsics.areEqual(this.testTagId, item.testTagId) && Intrinsics.areEqual(this.header, item.header) && Intrinsics.areEqual(this.tag, item.tag) && Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.titleSuffix1, item.titleSuffix1) && Intrinsics.areEqual(this.titleSuffix2, item.titleSuffix2) && Intrinsics.areEqual(this.subTitle, item.subTitle) && Intrinsics.areEqual(this.description, item.description) && Intrinsics.areEqual(this.descriptionSuffix, item.descriptionSuffix) && Intrinsics.areEqual(this.footerStart, item.footerStart) && Intrinsics.areEqual(this.footerEnd, item.footerEnd) && Intrinsics.areEqual(this.link, item.link) && Intrinsics.areEqual(this.alert, item.alert) && this.makeItShimmer == item.makeItShimmer;
        }

        public int hashCode() {
            int hashCode = this.id.hashCode() * 31;
            String str = this.testTagId;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.header;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            TagData tagData = this.tag;
            int hashCode4 = (hashCode3 + (tagData == null ? 0 : tagData.hashCode())) * 31;
            String str3 = this.title;
            int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.titleSuffix1;
            int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.titleSuffix2;
            int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.subTitle;
            int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.description;
            int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.descriptionSuffix;
            int hashCode10 = (hashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
            FooterStart footerStart = this.footerStart;
            int hashCode11 = (hashCode10 + (footerStart == null ? 0 : footerStart.hashCode())) * 31;
            FooterEnd footerEnd = this.footerEnd;
            int hashCode12 = (hashCode11 + (footerEnd == null ? 0 : footerEnd.hashCode())) * 31;
            LinkData linkData = this.link;
            int hashCode13 = (hashCode12 + (linkData == null ? 0 : linkData.hashCode())) * 31;
            AlertData alertData = this.alert;
            return ((hashCode13 + (alertData != null ? alertData.hashCode() : 0)) * 31) + Boolean.hashCode(this.makeItShimmer);
        }

        public String toString() {
            return "Item(id=" + this.id + ", testTagId=" + this.testTagId + ", header=" + this.header + ", tag=" + this.tag + ", title=" + this.title + ", titleSuffix1=" + this.titleSuffix1 + ", titleSuffix2=" + this.titleSuffix2 + ", subTitle=" + this.subTitle + ", description=" + this.description + ", descriptionSuffix=" + this.descriptionSuffix + ", footerStart=" + this.footerStart + ", footerEnd=" + this.footerEnd + ", link=" + this.link + ", alert=" + this.alert + ", makeItShimmer=" + this.makeItShimmer + ")";
        }

        public /* synthetic */ Item(String str, String str2, String str3, TagData tagData, String str4, String str5, String str6, String str7, String str8, String str9, FooterStart footerStart, FooterEnd footerEnd, LinkData linkData, AlertData alertData, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : tagData, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : footerStart, (i & 2048) != 0 ? null : footerEnd, (i & 4096) != 0 ? null : linkData, (i & 8192) != 0 ? null : alertData, z);
        }

        @Override // com.moneyfarm.sections.account.fundingdetails.screens.FundingDetail
        public String getId() {
            return this.id;
        }

        public final String getTestTagId() {
            return this.testTagId;
        }

        public final String getHeader() {
            return this.header;
        }

        public final TagData getTag() {
            return this.tag;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getTitleSuffix1() {
            return this.titleSuffix1;
        }

        public final String getTitleSuffix2() {
            return this.titleSuffix2;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getDescriptionSuffix() {
            return this.descriptionSuffix;
        }

        public final FooterStart getFooterStart() {
            return this.footerStart;
        }

        public final FooterEnd getFooterEnd() {
            return this.footerEnd;
        }

        public final LinkData getLink() {
            return this.link;
        }

        public final AlertData getAlert() {
            return this.alert;
        }

        public final boolean getMakeItShimmer() {
            return this.makeItShimmer;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Item(String id, String str, String str2, TagData tagData, String str3, String str4, String str5, String str6, String str7, String str8, FooterStart footerStart, FooterEnd footerEnd, LinkData linkData, AlertData alertData, boolean z) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.testTagId = str;
            this.header = str2;
            this.tag = tagData;
            this.title = str3;
            this.titleSuffix1 = str4;
            this.titleSuffix2 = str5;
            this.subTitle = str6;
            this.description = str7;
            this.descriptionSuffix = str8;
            this.footerStart = footerStart;
            this.footerEnd = footerEnd;
            this.link = linkData;
            this.alert = alertData;
            this.makeItShimmer = z;
        }
    }

    private FundingDetail(String str) {
        this.id = str;
    }

    public String getId() {
        return this.id;
    }

    /* compiled from: FundingDetailsItem.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\u007f\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\rHÆ\u0001J\u0013\u0010.\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001e¨\u00064"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail$PensionItem;", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;", "id", "", "testTagId", "header", "tag", "Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;", "title", "subtitle", "description", "footer", "blurFooter", "", "alert", "Lcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;", "makeItShimmer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;Z)V", "getId", "()Ljava/lang/String;", "getTestTagId", "getHeader", "getTag", "()Lcom/moneyfarm/sections/account/fundingdetails/screens/TagData;", "getTitle", "getSubtitle", "getDescription", "getFooter", "getBlurFooter", "()Z", "getAlert", "()Lcom/moneyfarm/sections/account/fundingdetails/screens/AlertData;", "getMakeItShimmer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionItem extends FundingDetail {
        public static final int $stable = 8;
        private final AlertData alert;
        private final boolean blurFooter;
        private final String description;
        private final String footer;
        private final String header;
        private final String id;
        private final boolean makeItShimmer;
        private final String subtitle;
        private final TagData tag;
        private final String testTagId;
        private final String title;

        public static /* synthetic */ PensionItem copy$default(PensionItem pensionItem, String str, String str2, String str3, TagData tagData, String str4, String str5, String str6, String str7, boolean z, AlertData alertData, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pensionItem.id;
            }
            if ((i & 2) != 0) {
                str2 = pensionItem.testTagId;
            }
            if ((i & 4) != 0) {
                str3 = pensionItem.header;
            }
            if ((i & 8) != 0) {
                tagData = pensionItem.tag;
            }
            if ((i & 16) != 0) {
                str4 = pensionItem.title;
            }
            if ((i & 32) != 0) {
                str5 = pensionItem.subtitle;
            }
            if ((i & 64) != 0) {
                str6 = pensionItem.description;
            }
            if ((i & 128) != 0) {
                str7 = pensionItem.footer;
            }
            if ((i & 256) != 0) {
                z = pensionItem.blurFooter;
            }
            if ((i & 512) != 0) {
                alertData = pensionItem.alert;
            }
            if ((i & 1024) != 0) {
                z2 = pensionItem.makeItShimmer;
            }
            AlertData alertData2 = alertData;
            boolean z3 = z2;
            String str8 = str7;
            boolean z4 = z;
            String str9 = str5;
            String str10 = str6;
            String str11 = str4;
            String str12 = str3;
            return pensionItem.copy(str, str2, str12, tagData, str11, str9, str10, str8, z4, alertData2, z3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component10, reason: from getter */
        public final AlertData getAlert() {
            return this.alert;
        }

        /* renamed from: component11, reason: from getter */
        public final boolean getMakeItShimmer() {
            return this.makeItShimmer;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTestTagId() {
            return this.testTagId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: component4, reason: from getter */
        public final TagData getTag() {
            return this.tag;
        }

        /* renamed from: component5, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component6, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component7, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component8, reason: from getter */
        public final String getFooter() {
            return this.footer;
        }

        /* renamed from: component9, reason: from getter */
        public final boolean getBlurFooter() {
            return this.blurFooter;
        }

        public final PensionItem copy(String id, String testTagId, String header, TagData tag, String title, String subtitle, String description, String footer, boolean blurFooter, AlertData alert, boolean makeItShimmer) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            return new PensionItem(id, testTagId, header, tag, title, subtitle, description, footer, blurFooter, alert, makeItShimmer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionItem)) {
                return false;
            }
            PensionItem pensionItem = (PensionItem) other;
            return Intrinsics.areEqual(this.id, pensionItem.id) && Intrinsics.areEqual(this.testTagId, pensionItem.testTagId) && Intrinsics.areEqual(this.header, pensionItem.header) && Intrinsics.areEqual(this.tag, pensionItem.tag) && Intrinsics.areEqual(this.title, pensionItem.title) && Intrinsics.areEqual(this.subtitle, pensionItem.subtitle) && Intrinsics.areEqual(this.description, pensionItem.description) && Intrinsics.areEqual(this.footer, pensionItem.footer) && this.blurFooter == pensionItem.blurFooter && Intrinsics.areEqual(this.alert, pensionItem.alert) && this.makeItShimmer == pensionItem.makeItShimmer;
        }

        public int hashCode() {
            int hashCode = this.id.hashCode() * 31;
            String str = this.testTagId;
            int hashCode2 = (((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.header.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
            String str2 = this.description;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.footer;
            int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.blurFooter)) * 31;
            AlertData alertData = this.alert;
            return ((hashCode4 + (alertData != null ? alertData.hashCode() : 0)) * 31) + Boolean.hashCode(this.makeItShimmer);
        }

        public String toString() {
            return "PensionItem(id=" + this.id + ", testTagId=" + this.testTagId + ", header=" + this.header + ", tag=" + this.tag + ", title=" + this.title + ", subtitle=" + this.subtitle + ", description=" + this.description + ", footer=" + this.footer + ", blurFooter=" + this.blurFooter + ", alert=" + this.alert + ", makeItShimmer=" + this.makeItShimmer + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ PensionItem(String str, String str2, String str3, TagData tagData, String str4, String str5, String str6, String str7, boolean z, AlertData alertData, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, tagData, str4, str5, str6, str7, z, r12, r13);
            boolean z3;
            AlertData alertData2;
            str2 = (i & 2) != 0 ? null : str2;
            str6 = (i & 64) != 0 ? null : str6;
            str7 = (i & 128) != 0 ? null : str7;
            z = (i & 256) != 0 ? false : z;
            if ((i & 512) != 0) {
                z3 = z2;
                alertData2 = null;
            } else {
                z3 = z2;
                alertData2 = alertData;
            }
        }

        @Override // com.moneyfarm.sections.account.fundingdetails.screens.FundingDetail
        public String getId() {
            return this.id;
        }

        public final String getTestTagId() {
            return this.testTagId;
        }

        public final String getHeader() {
            return this.header;
        }

        public final TagData getTag() {
            return this.tag;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getFooter() {
            return this.footer;
        }

        public final boolean getBlurFooter() {
            return this.blurFooter;
        }

        public final AlertData getAlert() {
            return this.alert;
        }

        public final boolean getMakeItShimmer() {
            return this.makeItShimmer;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionItem(String id, String str, String header, TagData tag, String title, String subtitle, String str2, String str3, boolean z, AlertData alertData, boolean z2) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.id = id;
            this.testTagId = str;
            this.header = header;
            this.tag = tag;
            this.title = title;
            this.subtitle = subtitle;
            this.description = str2;
            this.footer = str3;
            this.blurFooter = z;
            this.alert = alertData;
            this.makeItShimmer = z2;
        }
    }

    /* compiled from: FundingDetailsItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail$Title;", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;", "id", "", "title", "makeItShimmer", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getMakeItShimmer", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Title extends FundingDetail {
        public static final int $stable = 0;
        private final String id;
        private final boolean makeItShimmer;
        private final String title;

        public static /* synthetic */ Title copy$default(Title title, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = title.id;
            }
            if ((i & 2) != 0) {
                str2 = title.title;
            }
            if ((i & 4) != 0) {
                z = title.makeItShimmer;
            }
            return title.copy(str, str2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getMakeItShimmer() {
            return this.makeItShimmer;
        }

        public final Title copy(String id, String title, boolean makeItShimmer) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            return new Title(id, title, makeItShimmer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.areEqual(this.id, title.id) && Intrinsics.areEqual(this.title, title.title) && this.makeItShimmer == title.makeItShimmer;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.makeItShimmer);
        }

        public String toString() {
            return "Title(id=" + this.id + ", title=" + this.title + ", makeItShimmer=" + this.makeItShimmer + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Title(String id, String title, boolean z) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = id;
            this.title = title;
            this.makeItShimmer = z;
        }

        @Override // com.moneyfarm.sections.account.fundingdetails.screens.FundingDetail
        public String getId() {
            return this.id;
        }

        public final boolean getMakeItShimmer() {
            return this.makeItShimmer;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: FundingDetailsItem.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail$InfoCard;", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;", "id", "", "title", "description", "cta", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getCta", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InfoCard extends FundingDetail {
        public static final int $stable = 0;
        private final String cta;
        private final String description;
        private final String id;
        private final Function0<Unit> onClick;
        private final String title;

        public static /* synthetic */ InfoCard copy$default(InfoCard infoCard, String str, String str2, String str3, String str4, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = infoCard.id;
            }
            if ((i & 2) != 0) {
                str2 = infoCard.title;
            }
            if ((i & 4) != 0) {
                str3 = infoCard.description;
            }
            if ((i & 8) != 0) {
                str4 = infoCard.cta;
            }
            if ((i & 16) != 0) {
                function0 = infoCard.onClick;
            }
            Function0 function02 = function0;
            String str5 = str3;
            return infoCard.copy(str, str2, str5, str4, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component4, reason: from getter */
        public final String getCta() {
            return this.cta;
        }

        public final Function0<Unit> component5() {
            return this.onClick;
        }

        public final InfoCard copy(String id, String title, String description, String cta, Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            return new InfoCard(id, title, description, cta, onClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfoCard)) {
                return false;
            }
            InfoCard infoCard = (InfoCard) other;
            return Intrinsics.areEqual(this.id, infoCard.id) && Intrinsics.areEqual(this.title, infoCard.title) && Intrinsics.areEqual(this.description, infoCard.description) && Intrinsics.areEqual(this.cta, infoCard.cta) && Intrinsics.areEqual(this.onClick, infoCard.onClick);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.cta.hashCode()) * 31) + this.onClick.hashCode();
        }

        public String toString() {
            return "InfoCard(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", cta=" + this.cta + ", onClick=" + this.onClick + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InfoCard(String id, String title, String description, String cta, Function0<Unit> onClick) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.id = id;
            this.title = title;
            this.description = description;
            this.cta = cta;
            this.onClick = onClick;
        }

        public final String getCta() {
            return this.cta;
        }

        public final String getDescription() {
            return this.description;
        }

        @Override // com.moneyfarm.sections.account.fundingdetails.screens.FundingDetail
        public String getId() {
            return this.id;
        }

        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        public final String getTitle() {
            return this.title;
        }
    }
}
