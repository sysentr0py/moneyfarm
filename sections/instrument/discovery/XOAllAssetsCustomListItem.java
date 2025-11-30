package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOAllAssetsCustomListItem.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem;", "", "Header", "BrowseAllAction", "Footer", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem$BrowseAllAction;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem$Footer;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem$Header;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface XOAllAssetsCustomListItem {

    /* compiled from: XOAllAssetsCustomListItem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem$Header;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem;", "totalAssetsCount", "", "collectionDescription", "", "<init>", "(ILjava/lang/String;)V", "getTotalAssetsCount", "()I", "getCollectionDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header implements XOAllAssetsCustomListItem {
        public static final int $stable = 0;
        private final String collectionDescription;
        private final int totalAssetsCount;

        public static /* synthetic */ Header copy$default(Header header, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = header.totalAssetsCount;
            }
            if ((i2 & 2) != 0) {
                str = header.collectionDescription;
            }
            return header.copy(i, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getTotalAssetsCount() {
            return this.totalAssetsCount;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCollectionDescription() {
            return this.collectionDescription;
        }

        public final Header copy(int totalAssetsCount, String collectionDescription) {
            return new Header(totalAssetsCount, collectionDescription);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return this.totalAssetsCount == header.totalAssetsCount && Intrinsics.areEqual(this.collectionDescription, header.collectionDescription);
        }

        public int hashCode() {
            int hashCode = Integer.hashCode(this.totalAssetsCount) * 31;
            String str = this.collectionDescription;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Header(totalAssetsCount=" + this.totalAssetsCount + ", collectionDescription=" + this.collectionDescription + ")";
        }

        public Header(int i, String str) {
            this.totalAssetsCount = i;
            this.collectionDescription = str;
        }

        public final String getCollectionDescription() {
            return this.collectionDescription;
        }

        public final int getTotalAssetsCount() {
            return this.totalAssetsCount;
        }
    }

    /* compiled from: XOAllAssetsCustomListItem.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem$BrowseAllAction;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "constructor-impl", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class BrowseAllAction implements XOAllAssetsCustomListItem {
        private final AssetTypeEntity assetType;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ BrowseAllAction m19188boximpl(AssetTypeEntity assetTypeEntity) {
            return new BrowseAllAction(assetTypeEntity);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static AssetTypeEntity m19189constructorimpl(AssetTypeEntity assetTypeEntity) {
            return assetTypeEntity;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m19190equalsimpl(AssetTypeEntity assetTypeEntity, Object obj) {
            return (obj instanceof BrowseAllAction) && assetTypeEntity == ((BrowseAllAction) obj).m19194unboximpl();
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m19191equalsimpl0(AssetTypeEntity assetTypeEntity, AssetTypeEntity assetTypeEntity2) {
            return assetTypeEntity == assetTypeEntity2;
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m19192hashCodeimpl(AssetTypeEntity assetTypeEntity) {
            if (assetTypeEntity == null) {
                return 0;
            }
            return assetTypeEntity.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m19193toStringimpl(AssetTypeEntity assetTypeEntity) {
            return "BrowseAllAction(assetType=" + assetTypeEntity + ")";
        }

        public boolean equals(Object obj) {
            return m19190equalsimpl(this.assetType, obj);
        }

        public int hashCode() {
            return m19192hashCodeimpl(this.assetType);
        }

        public String toString() {
            return m19193toStringimpl(this.assetType);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ AssetTypeEntity m19194unboximpl() {
            return this.assetType;
        }

        private /* synthetic */ BrowseAllAction(AssetTypeEntity assetTypeEntity) {
            this.assetType = assetTypeEntity;
        }

        public final AssetTypeEntity getAssetType() {
            return this.assetType;
        }
    }

    /* compiled from: XOAllAssetsCustomListItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem$Footer;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem;", "content", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getContent", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class Footer implements XOAllAssetsCustomListItem {
        private final String content;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Footer m19195boximpl(String str) {
            return new Footer(str);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static String m19196constructorimpl(String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return content;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m19197equalsimpl(String str, Object obj) {
            return (obj instanceof Footer) && Intrinsics.areEqual(str, ((Footer) obj).m19201unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m19198equalsimpl0(String str, String str2) {
            return Intrinsics.areEqual(str, str2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m19199hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m19200toStringimpl(String str) {
            return "Footer(content=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m19197equalsimpl(this.content, obj);
        }

        public int hashCode() {
            return m19199hashCodeimpl(this.content);
        }

        public String toString() {
            return m19200toStringimpl(this.content);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m19201unboximpl() {
            return this.content;
        }

        private /* synthetic */ Footer(String str) {
            this.content = str;
        }

        public final String getContent() {
            return this.content;
        }
    }
}
