package com.moneyfarm.sections.instrument.discovery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XODiscoveryRootArgs.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001fB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;", "", "portfolioId", "", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "initialAssetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", ProductIntroRoute.LAUNCH_MODE, "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/XOProductEntity;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;)V", "getPortfolioId", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getInitialAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getLaunchMode", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "LaunchMode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class XODiscoveryRootArgs {
    public static final int $stable = 8;
    private final AssetTypeEntity initialAssetType;
    private final LaunchMode launchMode;
    private final String portfolioId;
    private final XOProductEntity product;

    public static /* synthetic */ XODiscoveryRootArgs copy$default(XODiscoveryRootArgs xODiscoveryRootArgs, String str, XOProductEntity xOProductEntity, AssetTypeEntity assetTypeEntity, LaunchMode launchMode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xODiscoveryRootArgs.portfolioId;
        }
        if ((i & 2) != 0) {
            xOProductEntity = xODiscoveryRootArgs.product;
        }
        if ((i & 4) != 0) {
            assetTypeEntity = xODiscoveryRootArgs.initialAssetType;
        }
        if ((i & 8) != 0) {
            launchMode = xODiscoveryRootArgs.launchMode;
        }
        return xODiscoveryRootArgs.copy(str, xOProductEntity, assetTypeEntity, launchMode);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final XOProductEntity getProduct() {
        return this.product;
    }

    /* renamed from: component3, reason: from getter */
    public final AssetTypeEntity getInitialAssetType() {
        return this.initialAssetType;
    }

    /* renamed from: component4, reason: from getter */
    public final LaunchMode getLaunchMode() {
        return this.launchMode;
    }

    public final XODiscoveryRootArgs copy(String portfolioId, XOProductEntity product, AssetTypeEntity initialAssetType, LaunchMode launchMode) {
        Intrinsics.checkNotNullParameter(product, "product");
        return new XODiscoveryRootArgs(portfolioId, product, initialAssetType, launchMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XODiscoveryRootArgs)) {
            return false;
        }
        XODiscoveryRootArgs xODiscoveryRootArgs = (XODiscoveryRootArgs) other;
        return Intrinsics.areEqual(this.portfolioId, xODiscoveryRootArgs.portfolioId) && this.product == xODiscoveryRootArgs.product && this.initialAssetType == xODiscoveryRootArgs.initialAssetType && Intrinsics.areEqual(this.launchMode, xODiscoveryRootArgs.launchMode);
    }

    public int hashCode() {
        String str = this.portfolioId;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.product.hashCode()) * 31;
        AssetTypeEntity assetTypeEntity = this.initialAssetType;
        int hashCode2 = (hashCode + (assetTypeEntity == null ? 0 : assetTypeEntity.hashCode())) * 31;
        LaunchMode launchMode = this.launchMode;
        return hashCode2 + (launchMode != null ? launchMode.hashCode() : 0);
    }

    public String toString() {
        return "XODiscoveryRootArgs(portfolioId=" + this.portfolioId + ", product=" + this.product + ", initialAssetType=" + this.initialAssetType + ", launchMode=" + this.launchMode + ")";
    }

    public XODiscoveryRootArgs(String str, XOProductEntity product, AssetTypeEntity assetTypeEntity, LaunchMode launchMode) {
        Intrinsics.checkNotNullParameter(product, "product");
        this.portfolioId = str;
        this.product = product;
        this.initialAssetType = assetTypeEntity;
        this.launchMode = launchMode;
    }

    public final AssetTypeEntity getInitialAssetType() {
        return this.initialAssetType;
    }

    public final LaunchMode getLaunchMode() {
        return this.launchMode;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final XOProductEntity getProduct() {
        return this.product;
    }

    /* compiled from: XODiscoveryRootArgs.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "Landroid/os/Parcelable;", "OpenCollectionInDiscovery", "OpenInstrumentInDiscovery", "OpenSearch", "OpenCollection", "RecurringPlanInstrumentSelection", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$OpenCollection;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$OpenCollectionInDiscovery;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$OpenInstrumentInDiscovery;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$OpenSearch;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$RecurringPlanInstrumentSelection;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface LaunchMode extends Parcelable {

        /* compiled from: XODiscoveryRootArgs.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0005J\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$OpenCollectionInDiscovery;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "id", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getId", "()Ljava/lang/String;", "describeContents", "", "describeContents-impl", "(Ljava/lang/String;)I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "toString-impl", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "writeToParcel-impl", "(Ljava/lang/String;Landroid/os/Parcel;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class OpenCollectionInDiscovery implements LaunchMode {
            public static final Parcelable.Creator<OpenCollectionInDiscovery> CREATOR = new Creator();
            private final String id;

            /* compiled from: XODiscoveryRootArgs.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<OpenCollectionInDiscovery> {
                @Override // android.os.Parcelable.Creator
                public /* bridge */ /* synthetic */ OpenCollectionInDiscovery createFromParcel(Parcel parcel) {
                    return OpenCollectionInDiscovery.m19285boximpl(m19294createFromParcel6dBd67Q(parcel));
                }

                /* renamed from: createFromParcel-6dBd67Q, reason: not valid java name */
                public final String m19294createFromParcel6dBd67Q(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return OpenCollectionInDiscovery.m19286constructorimpl(parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OpenCollectionInDiscovery[] newArray(int i) {
                    return new OpenCollectionInDiscovery[i];
                }
            }

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ OpenCollectionInDiscovery m19285boximpl(String str) {
                return new OpenCollectionInDiscovery(str);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static String m19286constructorimpl(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return id;
            }

            /* renamed from: describeContents-impl, reason: not valid java name */
            public static final int m19287describeContentsimpl(String str) {
                return 0;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19288equalsimpl(String str, Object obj) {
                return (obj instanceof OpenCollectionInDiscovery) && Intrinsics.areEqual(str, ((OpenCollectionInDiscovery) obj).m19293unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19289equalsimpl0(String str, String str2) {
                return Intrinsics.areEqual(str, str2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19290hashCodeimpl(String str) {
                return str.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19291toStringimpl(String str) {
                return "OpenCollectionInDiscovery(id=" + str + ")";
            }

            /* renamed from: writeToParcel-impl, reason: not valid java name */
            public static final void m19292writeToParcelimpl(String str, Parcel dest, int i) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(str);
            }

            public boolean equals(Object obj) {
                return m19288equalsimpl(this.id, obj);
            }

            public int hashCode() {
                return m19290hashCodeimpl(this.id);
            }

            public String toString() {
                return m19291toStringimpl(this.id);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ String m19293unboximpl() {
                return this.id;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return m19287describeContentsimpl(this.id);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int i) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                m19292writeToParcelimpl(this.id, dest, i);
            }

            private /* synthetic */ OpenCollectionInDiscovery(String str) {
                this.id = str;
            }

            public final String getId() {
                return this.id;
            }
        }

        /* compiled from: XODiscoveryRootArgs.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$OpenInstrumentInDiscovery;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "id", "", "isRecurring", "", "<init>", "(Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class OpenInstrumentInDiscovery implements LaunchMode {
            public static final int $stable = 0;
            public static final Parcelable.Creator<OpenInstrumentInDiscovery> CREATOR = new Creator();
            private final String id;
            private final boolean isRecurring;

            /* compiled from: XODiscoveryRootArgs.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<OpenInstrumentInDiscovery> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OpenInstrumentInDiscovery createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new OpenInstrumentInDiscovery(parcel.readString(), parcel.readInt() != 0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OpenInstrumentInDiscovery[] newArray(int i) {
                    return new OpenInstrumentInDiscovery[i];
                }
            }

            public static /* synthetic */ OpenInstrumentInDiscovery copy$default(OpenInstrumentInDiscovery openInstrumentInDiscovery, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openInstrumentInDiscovery.id;
                }
                if ((i & 2) != 0) {
                    z = openInstrumentInDiscovery.isRecurring;
                }
                return openInstrumentInDiscovery.copy(str, z);
            }

            /* renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* renamed from: component2, reason: from getter */
            public final boolean getIsRecurring() {
                return this.isRecurring;
            }

            public final OpenInstrumentInDiscovery copy(String id, boolean isRecurring) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new OpenInstrumentInDiscovery(id, isRecurring);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OpenInstrumentInDiscovery)) {
                    return false;
                }
                OpenInstrumentInDiscovery openInstrumentInDiscovery = (OpenInstrumentInDiscovery) other;
                return Intrinsics.areEqual(this.id, openInstrumentInDiscovery.id) && this.isRecurring == openInstrumentInDiscovery.isRecurring;
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + Boolean.hashCode(this.isRecurring);
            }

            public String toString() {
                return "OpenInstrumentInDiscovery(id=" + this.id + ", isRecurring=" + this.isRecurring + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.id);
                dest.writeInt(this.isRecurring ? 1 : 0);
            }

            public OpenInstrumentInDiscovery(String id, boolean z) {
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
                this.isRecurring = z;
            }

            public final String getId() {
                return this.id;
            }

            public final boolean isRecurring() {
                return this.isRecurring;
            }
        }

        /* compiled from: XODiscoveryRootArgs.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$OpenSearch;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class OpenSearch implements LaunchMode {
            public static final int $stable = 0;
            public static final OpenSearch INSTANCE = new OpenSearch();
            public static final Parcelable.Creator<OpenSearch> CREATOR = new Creator();

            /* compiled from: XODiscoveryRootArgs.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<OpenSearch> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OpenSearch createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return OpenSearch.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OpenSearch[] newArray(int i) {
                    return new OpenSearch[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OpenSearch)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 352003306;
            }

            public String toString() {
                return "OpenSearch";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private OpenSearch() {
            }
        }

        /* compiled from: XODiscoveryRootArgs.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$OpenCollection;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "id", "", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class OpenCollection implements LaunchMode {
            public static final int $stable = 0;
            public static final Parcelable.Creator<OpenCollection> CREATOR = new Creator();
            private final String id;
            private final String title;

            /* compiled from: XODiscoveryRootArgs.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<OpenCollection> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OpenCollection createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new OpenCollection(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OpenCollection[] newArray(int i) {
                    return new OpenCollection[i];
                }
            }

            public static /* synthetic */ OpenCollection copy$default(OpenCollection openCollection, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openCollection.id;
                }
                if ((i & 2) != 0) {
                    str2 = openCollection.title;
                }
                return openCollection.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* renamed from: component2, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final OpenCollection copy(String id, String title) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(title, "title");
                return new OpenCollection(id, title);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OpenCollection)) {
                    return false;
                }
                OpenCollection openCollection = (OpenCollection) other;
                return Intrinsics.areEqual(this.id, openCollection.id) && Intrinsics.areEqual(this.title, openCollection.title);
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + this.title.hashCode();
            }

            public String toString() {
                return "OpenCollection(id=" + this.id + ", title=" + this.title + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.id);
                dest.writeString(this.title);
            }

            public OpenCollection(String id, String title) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(title, "title");
                this.id = id;
                this.title = title;
            }

            public final String getId() {
                return this.id;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* compiled from: XODiscoveryRootArgs.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode$RecurringPlanInstrumentSelection;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class RecurringPlanInstrumentSelection implements LaunchMode {
            public static final int $stable = 0;
            public static final RecurringPlanInstrumentSelection INSTANCE = new RecurringPlanInstrumentSelection();
            public static final Parcelable.Creator<RecurringPlanInstrumentSelection> CREATOR = new Creator();

            /* compiled from: XODiscoveryRootArgs.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<RecurringPlanInstrumentSelection> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final RecurringPlanInstrumentSelection createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return RecurringPlanInstrumentSelection.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final RecurringPlanInstrumentSelection[] newArray(int i) {
                    return new RecurringPlanInstrumentSelection[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RecurringPlanInstrumentSelection)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 773492279;
            }

            public String toString() {
                return "RecurringPlanInstrumentSelection";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private RecurringPlanInstrumentSelection() {
            }
        }
    }
}
