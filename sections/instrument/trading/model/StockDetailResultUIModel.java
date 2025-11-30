package com.moneyfarm.sections.instrument.trading.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StockDetailResultUIModel.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001eHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/StockDetailResultUIModel;", "Landroid/os/Parcelable;", "title", "", "description", "info", "typeOrder", "status", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingResultUI;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingResultUI;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getInfo", "getTypeOrder", "getStatus", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingResultUI;", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class StockDetailResultUIModel implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<StockDetailResultUIModel> CREATOR = new Creator();
    private final AssetTypeEntity assetType;
    private final String description;
    private final String info;
    private final InstrumentTradingResultUI status;
    private final String title;
    private final String typeOrder;

    /* compiled from: StockDetailResultUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Creator implements Parcelable.Creator<StockDetailResultUIModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StockDetailResultUIModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StockDetailResultUIModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), InstrumentTradingResultUI.valueOf(parcel.readString()), AssetTypeEntity.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StockDetailResultUIModel[] newArray(int i) {
            return new StockDetailResultUIModel[i];
        }
    }

    public static /* synthetic */ StockDetailResultUIModel copy$default(StockDetailResultUIModel stockDetailResultUIModel, String str, String str2, String str3, String str4, InstrumentTradingResultUI instrumentTradingResultUI, AssetTypeEntity assetTypeEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stockDetailResultUIModel.title;
        }
        if ((i & 2) != 0) {
            str2 = stockDetailResultUIModel.description;
        }
        if ((i & 4) != 0) {
            str3 = stockDetailResultUIModel.info;
        }
        if ((i & 8) != 0) {
            str4 = stockDetailResultUIModel.typeOrder;
        }
        if ((i & 16) != 0) {
            instrumentTradingResultUI = stockDetailResultUIModel.status;
        }
        if ((i & 32) != 0) {
            assetTypeEntity = stockDetailResultUIModel.assetType;
        }
        InstrumentTradingResultUI instrumentTradingResultUI2 = instrumentTradingResultUI;
        AssetTypeEntity assetTypeEntity2 = assetTypeEntity;
        return stockDetailResultUIModel.copy(str, str2, str3, str4, instrumentTradingResultUI2, assetTypeEntity2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTypeOrder() {
        return this.typeOrder;
    }

    /* renamed from: component5, reason: from getter */
    public final InstrumentTradingResultUI getStatus() {
        return this.status;
    }

    /* renamed from: component6, reason: from getter */
    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final StockDetailResultUIModel copy(String title, String description, String info, String typeOrder, InstrumentTradingResultUI status, AssetTypeEntity assetType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(typeOrder, "typeOrder");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        return new StockDetailResultUIModel(title, description, info, typeOrder, status, assetType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockDetailResultUIModel)) {
            return false;
        }
        StockDetailResultUIModel stockDetailResultUIModel = (StockDetailResultUIModel) other;
        return Intrinsics.areEqual(this.title, stockDetailResultUIModel.title) && Intrinsics.areEqual(this.description, stockDetailResultUIModel.description) && Intrinsics.areEqual(this.info, stockDetailResultUIModel.info) && Intrinsics.areEqual(this.typeOrder, stockDetailResultUIModel.typeOrder) && this.status == stockDetailResultUIModel.status && this.assetType == stockDetailResultUIModel.assetType;
    }

    public int hashCode() {
        int hashCode = ((this.title.hashCode() * 31) + this.description.hashCode()) * 31;
        String str = this.info;
        return ((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.typeOrder.hashCode()) * 31) + this.status.hashCode()) * 31) + this.assetType.hashCode();
    }

    public String toString() {
        return "StockDetailResultUIModel(title=" + this.title + ", description=" + this.description + ", info=" + this.info + ", typeOrder=" + this.typeOrder + ", status=" + this.status + ", assetType=" + this.assetType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.info);
        dest.writeString(this.typeOrder);
        dest.writeString(this.status.name());
        dest.writeString(this.assetType.name());
    }

    public StockDetailResultUIModel(String title, String description, String str, String typeOrder, InstrumentTradingResultUI status, AssetTypeEntity assetType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(typeOrder, "typeOrder");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        this.title = title;
        this.description = description;
        this.info = str;
        this.typeOrder = typeOrder;
        this.status = status;
        this.assetType = assetType;
    }

    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getInfo() {
        return this.info;
    }

    public final InstrumentTradingResultUI getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTypeOrder() {
        return this.typeOrder;
    }
}
