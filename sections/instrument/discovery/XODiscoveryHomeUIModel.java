package com.moneyfarm.sections.instrument.discovery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.ui.models.ImageModel;
import io.sentry.protocol.Device;
import io.sentry.protocol.Request;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XODiscoveryHomeUIModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001f BK\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012*\u0010\u0007\u001a&\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\bj\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n`\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a&\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\bj\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n`\u000bHÆ\u0003JS\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062,\b\u0002\u0010\u0007\u001a&\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\bj\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n`\u000bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R5\u0010\u0007\u001a&\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\bj\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel;", "", "supportedAssetTypes", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel$AssetTypeConfig;", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "sections", "Ljava/util/LinkedHashMap;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionId;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", "Lkotlin/collections/LinkedHashMap;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/util/LinkedHashMap;)V", "getSupportedAssetTypes", "()Ljava/util/List;", "getSelectedAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getSections", "()Ljava/util/LinkedHashMap;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "SectionId", "SectionUIModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class XODiscoveryHomeUIModel {
    public static final int $stable = 8;
    private final LinkedHashMap<SectionId, SectionUIModel<?>> sections;
    private final AssetTypeEntity selectedAssetType;
    private final List<XODiscoveryParentModel.AssetTypeConfig> supportedAssetTypes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XODiscoveryHomeUIModel copy$default(XODiscoveryHomeUIModel xODiscoveryHomeUIModel, List list, AssetTypeEntity assetTypeEntity, LinkedHashMap linkedHashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xODiscoveryHomeUIModel.supportedAssetTypes;
        }
        if ((i & 2) != 0) {
            assetTypeEntity = xODiscoveryHomeUIModel.selectedAssetType;
        }
        if ((i & 4) != 0) {
            linkedHashMap = xODiscoveryHomeUIModel.sections;
        }
        return xODiscoveryHomeUIModel.copy(list, assetTypeEntity, linkedHashMap);
    }

    public final List<XODiscoveryParentModel.AssetTypeConfig> component1() {
        return this.supportedAssetTypes;
    }

    /* renamed from: component2, reason: from getter */
    public final AssetTypeEntity getSelectedAssetType() {
        return this.selectedAssetType;
    }

    public final LinkedHashMap<SectionId, SectionUIModel<?>> component3() {
        return this.sections;
    }

    public final XODiscoveryHomeUIModel copy(List<XODiscoveryParentModel.AssetTypeConfig> supportedAssetTypes, AssetTypeEntity selectedAssetType, LinkedHashMap<SectionId, SectionUIModel<?>> sections) {
        Intrinsics.checkNotNullParameter(supportedAssetTypes, "supportedAssetTypes");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new XODiscoveryHomeUIModel(supportedAssetTypes, selectedAssetType, sections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XODiscoveryHomeUIModel)) {
            return false;
        }
        XODiscoveryHomeUIModel xODiscoveryHomeUIModel = (XODiscoveryHomeUIModel) other;
        return Intrinsics.areEqual(this.supportedAssetTypes, xODiscoveryHomeUIModel.supportedAssetTypes) && this.selectedAssetType == xODiscoveryHomeUIModel.selectedAssetType && Intrinsics.areEqual(this.sections, xODiscoveryHomeUIModel.sections);
    }

    public int hashCode() {
        int hashCode = this.supportedAssetTypes.hashCode() * 31;
        AssetTypeEntity assetTypeEntity = this.selectedAssetType;
        return ((hashCode + (assetTypeEntity == null ? 0 : assetTypeEntity.hashCode())) * 31) + this.sections.hashCode();
    }

    public String toString() {
        return "XODiscoveryHomeUIModel(supportedAssetTypes=" + this.supportedAssetTypes + ", selectedAssetType=" + this.selectedAssetType + ", sections=" + this.sections + ")";
    }

    public XODiscoveryHomeUIModel(List<XODiscoveryParentModel.AssetTypeConfig> supportedAssetTypes, AssetTypeEntity assetTypeEntity, LinkedHashMap<SectionId, SectionUIModel<?>> sections) {
        Intrinsics.checkNotNullParameter(supportedAssetTypes, "supportedAssetTypes");
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.supportedAssetTypes = supportedAssetTypes;
        this.selectedAssetType = assetTypeEntity;
        this.sections = sections;
    }

    public final List<XODiscoveryParentModel.AssetTypeConfig> getSupportedAssetTypes() {
        return this.supportedAssetTypes;
    }

    public final AssetTypeEntity getSelectedAssetType() {
        return this.selectedAssetType;
    }

    public final LinkedHashMap<SectionId, SectionUIModel<?>> getSections() {
        return this.sections;
    }

    /* compiled from: XODiscoveryHomeUIModel.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionId;", "Landroid/os/Parcelable;", "value", "Ljava/util/UUID;", "constructor-impl", "(Ljava/util/UUID;)Ljava/util/UUID;", "describeContents", "", "describeContents-impl", "(Ljava/util/UUID;)I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/util/UUID;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(Ljava/util/UUID;)Ljava/lang/String;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "writeToParcel-impl", "(Ljava/util/UUID;Landroid/os/Parcel;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class SectionId implements Parcelable {
        public static final Parcelable.Creator<SectionId> CREATOR = new Creator();
        private final UUID value;

        /* compiled from: XODiscoveryHomeUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<SectionId> {
            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SectionId createFromParcel(Parcel parcel) {
                return SectionId.m19240boximpl(m19249createFromParcelpj1Vvvs(parcel));
            }

            /* renamed from: createFromParcel-pj1Vvvs, reason: not valid java name */
            public final UUID m19249createFromParcelpj1Vvvs(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return SectionId.m19241constructorimpl((UUID) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SectionId[] newArray(int i) {
                return new SectionId[i];
            }
        }

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ SectionId m19240boximpl(UUID uuid) {
            return new SectionId(uuid);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static UUID m19241constructorimpl(UUID value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        /* renamed from: describeContents-impl, reason: not valid java name */
        public static final int m19242describeContentsimpl(UUID uuid) {
            return 0;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m19243equalsimpl(UUID uuid, Object obj) {
            return (obj instanceof SectionId) && Intrinsics.areEqual(uuid, ((SectionId) obj).getValue());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m19244equalsimpl0(UUID uuid, UUID uuid2) {
            return Intrinsics.areEqual(uuid, uuid2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m19245hashCodeimpl(UUID uuid) {
            return uuid.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m19246toStringimpl(UUID uuid) {
            return "SectionId(value=" + uuid + ")";
        }

        /* renamed from: writeToParcel-impl, reason: not valid java name */
        public static final void m19247writeToParcelimpl(UUID uuid, Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(uuid);
        }

        public boolean equals(Object obj) {
            return m19243equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m19245hashCodeimpl(this.value);
        }

        public String toString() {
            return m19246toStringimpl(this.value);
        }

        /* renamed from: unbox-impl, reason: not valid java name and from getter */
        public final /* synthetic */ UUID getValue() {
            return this.value;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return m19242describeContentsimpl(this.value);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            m19247writeToParcelimpl(this.value, dest, i);
        }

        private /* synthetic */ SectionId(UUID uuid) {
            this.value = uuid;
        }
    }

    /* compiled from: XODiscoveryHomeUIModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\u0007\b\t\nR\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", ExifInterface.GPS_DIRECTION_TRUE, "", "state", "Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "getState", "()Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "CuratedCollections", "SingleCollection", "PromoCard", "CollectionGroup", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CollectionGroup;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$PromoCard;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface SectionUIModel<T> {
        XOUIStateModel<T> getState();

        /* compiled from: XODiscoveryHomeUIModel.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u0018B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u0088\u0001\u0004¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections$Item;", "state", "Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "constructor-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;)Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "getState", "()Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;)Ljava/lang/String;", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class CuratedCollections implements SectionUIModel<List<? extends Item>> {
            private final XOUIStateModel<List<Item>> state;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ CuratedCollections m19258boximpl(XOUIStateModel xOUIStateModel) {
                return new CuratedCollections(xOUIStateModel);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static XOUIStateModel<? extends List<? extends Item>> m19259constructorimpl(XOUIStateModel<? extends List<Item>> state) {
                Intrinsics.checkNotNullParameter(state, "state");
                return state;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19260equalsimpl(XOUIStateModel<? extends List<? extends Item>> xOUIStateModel, Object obj) {
                return (obj instanceof CuratedCollections) && Intrinsics.areEqual(xOUIStateModel, ((CuratedCollections) obj).getState());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19261equalsimpl0(XOUIStateModel<? extends List<? extends Item>> xOUIStateModel, XOUIStateModel<? extends List<? extends Item>> xOUIStateModel2) {
                return Intrinsics.areEqual(xOUIStateModel, xOUIStateModel2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19262hashCodeimpl(XOUIStateModel<? extends List<? extends Item>> xOUIStateModel) {
                return xOUIStateModel.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19263toStringimpl(XOUIStateModel<? extends List<? extends Item>> xOUIStateModel) {
                return "CuratedCollections(state=" + xOUIStateModel + ")";
            }

            public boolean equals(Object obj) {
                return m19260equalsimpl(this.state, obj);
            }

            public int hashCode() {
                return m19262hashCodeimpl(this.state);
            }

            public String toString() {
                return m19263toStringimpl(this.state);
            }

            /* renamed from: unbox-impl, reason: not valid java name and from getter */
            public final /* synthetic */ XOUIStateModel getState() {
                return this.state;
            }

            /* compiled from: XODiscoveryHomeUIModel.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections$Item;", "", "collectionId", "", "collectionTitle", "description", "icon", "Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;)V", "getCollectionId", "()Ljava/lang/String;", "getCollectionTitle", "getDescription", "getIcon", "()Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Item {
                public static final int $stable = 0;
                private final String collectionId;
                private final String collectionTitle;
                private final String description;
                private final RemoteIconUIModel icon;

                public static /* synthetic */ Item copy$default(Item item, String str, String str2, String str3, RemoteIconUIModel remoteIconUIModel, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = item.collectionId;
                    }
                    if ((i & 2) != 0) {
                        str2 = item.collectionTitle;
                    }
                    if ((i & 4) != 0) {
                        str3 = item.description;
                    }
                    if ((i & 8) != 0) {
                        remoteIconUIModel = item.icon;
                    }
                    return item.copy(str, str2, str3, remoteIconUIModel);
                }

                /* renamed from: component1, reason: from getter */
                public final String getCollectionId() {
                    return this.collectionId;
                }

                /* renamed from: component2, reason: from getter */
                public final String getCollectionTitle() {
                    return this.collectionTitle;
                }

                /* renamed from: component3, reason: from getter */
                public final String getDescription() {
                    return this.description;
                }

                /* renamed from: component4, reason: from getter */
                public final RemoteIconUIModel getIcon() {
                    return this.icon;
                }

                public final Item copy(String collectionId, String collectionTitle, String description, RemoteIconUIModel icon) {
                    Intrinsics.checkNotNullParameter(collectionId, "collectionId");
                    Intrinsics.checkNotNullParameter(collectionTitle, "collectionTitle");
                    return new Item(collectionId, collectionTitle, description, icon);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Item)) {
                        return false;
                    }
                    Item item = (Item) other;
                    return Intrinsics.areEqual(this.collectionId, item.collectionId) && Intrinsics.areEqual(this.collectionTitle, item.collectionTitle) && Intrinsics.areEqual(this.description, item.description) && Intrinsics.areEqual(this.icon, item.icon);
                }

                public int hashCode() {
                    int hashCode = ((this.collectionId.hashCode() * 31) + this.collectionTitle.hashCode()) * 31;
                    String str = this.description;
                    int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                    RemoteIconUIModel remoteIconUIModel = this.icon;
                    return hashCode2 + (remoteIconUIModel != null ? remoteIconUIModel.hashCode() : 0);
                }

                public String toString() {
                    return "Item(collectionId=" + this.collectionId + ", collectionTitle=" + this.collectionTitle + ", description=" + this.description + ", icon=" + this.icon + ")";
                }

                public Item(String collectionId, String collectionTitle, String str, RemoteIconUIModel remoteIconUIModel) {
                    Intrinsics.checkNotNullParameter(collectionId, "collectionId");
                    Intrinsics.checkNotNullParameter(collectionTitle, "collectionTitle");
                    this.collectionId = collectionId;
                    this.collectionTitle = collectionTitle;
                    this.description = str;
                    this.icon = remoteIconUIModel;
                }

                public final String getCollectionId() {
                    return this.collectionId;
                }

                public final String getCollectionTitle() {
                    return this.collectionTitle;
                }

                public final String getDescription() {
                    return this.description;
                }

                public final RemoteIconUIModel getIcon() {
                    return this.icon;
                }
            }

            private /* synthetic */ CuratedCollections(XOUIStateModel xOUIStateModel) {
                this.state = xOUIStateModel;
            }

            @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel
            public XOUIStateModel<List<? extends Item>> getState() {
                return this.state;
            }
        }

        /* compiled from: XODiscoveryHomeUIModel.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001$B?\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\fHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\nHÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", "", "Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;", "viewMode", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;", "collectionTitle", "", "collectionId", "totalCount", "", "state", "Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "<init>", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;Ljava/lang/String;Ljava/lang/String;ILcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;)V", "getViewMode", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;", "getCollectionTitle", "()Ljava/lang/String;", "getCollectionId", "getTotalCount", "()I", "getState", "()Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "ViewMode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class SingleCollection implements SectionUIModel<List<? extends XOAssetItemUIModel>> {
            public static final int $stable = 8;
            private final String collectionId;
            private final String collectionTitle;
            private final XOUIStateModel<List<XOAssetItemUIModel>> state;
            private final int totalCount;
            private final ViewMode viewMode;

            public static /* synthetic */ SingleCollection copy$default(SingleCollection singleCollection, ViewMode viewMode, String str, String str2, int i, XOUIStateModel xOUIStateModel, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    viewMode = singleCollection.viewMode;
                }
                if ((i2 & 2) != 0) {
                    str = singleCollection.collectionTitle;
                }
                if ((i2 & 4) != 0) {
                    str2 = singleCollection.collectionId;
                }
                if ((i2 & 8) != 0) {
                    i = singleCollection.totalCount;
                }
                if ((i2 & 16) != 0) {
                    xOUIStateModel = singleCollection.state;
                }
                XOUIStateModel xOUIStateModel2 = xOUIStateModel;
                String str3 = str2;
                return singleCollection.copy(viewMode, str, str3, i, xOUIStateModel2);
            }

            /* renamed from: component1, reason: from getter */
            public final ViewMode getViewMode() {
                return this.viewMode;
            }

            /* renamed from: component2, reason: from getter */
            public final String getCollectionTitle() {
                return this.collectionTitle;
            }

            /* renamed from: component3, reason: from getter */
            public final String getCollectionId() {
                return this.collectionId;
            }

            /* renamed from: component4, reason: from getter */
            public final int getTotalCount() {
                return this.totalCount;
            }

            public final XOUIStateModel<List<XOAssetItemUIModel>> component5() {
                return this.state;
            }

            public final SingleCollection copy(ViewMode viewMode, String collectionTitle, String collectionId, int totalCount, XOUIStateModel<? extends List<XOAssetItemUIModel>> state) {
                Intrinsics.checkNotNullParameter(viewMode, "viewMode");
                Intrinsics.checkNotNullParameter(state, "state");
                return new SingleCollection(viewMode, collectionTitle, collectionId, totalCount, state);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SingleCollection)) {
                    return false;
                }
                SingleCollection singleCollection = (SingleCollection) other;
                return this.viewMode == singleCollection.viewMode && Intrinsics.areEqual(this.collectionTitle, singleCollection.collectionTitle) && Intrinsics.areEqual(this.collectionId, singleCollection.collectionId) && this.totalCount == singleCollection.totalCount && Intrinsics.areEqual(this.state, singleCollection.state);
            }

            public int hashCode() {
                int hashCode = this.viewMode.hashCode() * 31;
                String str = this.collectionTitle;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.collectionId;
                return ((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.totalCount)) * 31) + this.state.hashCode();
            }

            public String toString() {
                return "SingleCollection(viewMode=" + this.viewMode + ", collectionTitle=" + this.collectionTitle + ", collectionId=" + this.collectionId + ", totalCount=" + this.totalCount + ", state=" + this.state + ")";
            }

            /* JADX WARN: Multi-variable type inference failed */
            public SingleCollection(ViewMode viewMode, String str, String str2, int i, XOUIStateModel<? extends List<XOAssetItemUIModel>> state) {
                Intrinsics.checkNotNullParameter(viewMode, "viewMode");
                Intrinsics.checkNotNullParameter(state, "state");
                this.viewMode = viewMode;
                this.collectionTitle = str;
                this.collectionId = str2;
                this.totalCount = i;
                this.state = state;
            }

            public final ViewMode getViewMode() {
                return this.viewMode;
            }

            public final String getCollectionTitle() {
                return this.collectionTitle;
            }

            public final String getCollectionId() {
                return this.collectionId;
            }

            public final int getTotalCount() {
                return this.totalCount;
            }

            @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel
            public XOUIStateModel<List<? extends XOAssetItemUIModel>> getState() {
                return this.state;
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: XODiscoveryHomeUIModel.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;", "", "<init>", "(Ljava/lang/String;I)V", "Large", "Small", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class ViewMode {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ ViewMode[] $VALUES;
                public static final ViewMode Large = new ViewMode("Large", 0);
                public static final ViewMode Small = new ViewMode("Small", 1);

                private static final /* synthetic */ ViewMode[] $values() {
                    return new ViewMode[]{Large, Small};
                }

                public static EnumEntries<ViewMode> getEntries() {
                    return $ENTRIES;
                }

                public static ViewMode valueOf(String str) {
                    return (ViewMode) Enum.valueOf(ViewMode.class, str);
                }

                public static ViewMode[] values() {
                    return (ViewMode[]) $VALUES.clone();
                }

                static {
                    ViewMode[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }

                private ViewMode(String str, int i) {
                }
            }
        }

        /* compiled from: XODiscoveryHomeUIModel.kt */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0010J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0010J\t\u0010 \u001a\u00020\nHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\fHÆ\u0003JR\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0003\u001a\u00020\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u00020\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u00020\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$PromoCard;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "description", "image", "Lcom/moneyfarm/ui/models/ImageModel;", "ctaLabel", "url", "", "state", "Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/ImageModel;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getDescription-JxLJQgU", "getImage", "()Lcom/moneyfarm/ui/models/ImageModel;", "getCtaLabel-JxLJQgU", "getUrl", "getState", "()Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "component1", "component1-JxLJQgU", "component2", "component2-JxLJQgU", "component3", "component4", "component4-JxLJQgU", "component5", "component6", "copy", "copy-fsnfZN8", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/ImageModel;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;)Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$PromoCard;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PromoCard implements SectionUIModel<Unit> {
            public static final int $stable = 0;
            private final String ctaLabel;
            private final String description;
            private final ImageModel image;
            private final XOUIStateModel<Unit> state;
            private final String title;
            private final String url;

            public /* synthetic */ PromoCard(String str, String str2, ImageModel imageModel, String str3, String str4, XOUIStateModel xOUIStateModel, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, imageModel, str3, str4, xOUIStateModel);
            }

            /* renamed from: copy-fsnfZN8$default, reason: not valid java name */
            public static /* synthetic */ PromoCard m19265copyfsnfZN8$default(PromoCard promoCard, String str, String str2, ImageModel imageModel, String str3, String str4, XOUIStateModel xOUIStateModel, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = promoCard.title;
                }
                if ((i & 2) != 0) {
                    str2 = promoCard.description;
                }
                if ((i & 4) != 0) {
                    imageModel = promoCard.image;
                }
                if ((i & 8) != 0) {
                    str3 = promoCard.ctaLabel;
                }
                if ((i & 16) != 0) {
                    str4 = promoCard.url;
                }
                if ((i & 32) != 0) {
                    xOUIStateModel = promoCard.state;
                }
                String str5 = str4;
                XOUIStateModel xOUIStateModel2 = xOUIStateModel;
                return promoCard.m19269copyfsnfZN8(str, str2, imageModel, str3, str5, xOUIStateModel2);
            }

            /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
            public final String getDescription() {
                return this.description;
            }

            /* renamed from: component3, reason: from getter */
            public final ImageModel getImage() {
                return this.image;
            }

            /* renamed from: component4-JxLJQgU, reason: not valid java name and from getter */
            public final String getCtaLabel() {
                return this.ctaLabel;
            }

            /* renamed from: component5, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final XOUIStateModel<Unit> component6() {
                return this.state;
            }

            /* renamed from: copy-fsnfZN8, reason: not valid java name */
            public final PromoCard m19269copyfsnfZN8(String title, String description, ImageModel image, String ctaLabel, String url, XOUIStateModel<Unit> state) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(image, "image");
                Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(state, "state");
                return new PromoCard(title, description, image, ctaLabel, url, state, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PromoCard)) {
                    return false;
                }
                PromoCard promoCard = (PromoCard) other;
                return MfSSmithersKey.m12706equalsimpl0(this.title, promoCard.title) && MfSSmithersKey.m12706equalsimpl0(this.description, promoCard.description) && Intrinsics.areEqual(this.image, promoCard.image) && MfSSmithersKey.m12706equalsimpl0(this.ctaLabel, promoCard.ctaLabel) && Intrinsics.areEqual(this.url, promoCard.url) && Intrinsics.areEqual(this.state, promoCard.state);
            }

            public int hashCode() {
                return (((((((((MfSSmithersKey.m12707hashCodeimpl(this.title) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.description)) * 31) + this.image.hashCode()) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.ctaLabel)) * 31) + this.url.hashCode()) * 31) + this.state.hashCode();
            }

            public String toString() {
                return "PromoCard(title=" + MfSSmithersKey.m12708toStringimpl(this.title) + ", description=" + MfSSmithersKey.m12708toStringimpl(this.description) + ", image=" + this.image + ", ctaLabel=" + MfSSmithersKey.m12708toStringimpl(this.ctaLabel) + ", url=" + this.url + ", state=" + this.state + ")";
            }

            private PromoCard(String title, String description, ImageModel image, String ctaLabel, String url, XOUIStateModel<Unit> state) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(image, "image");
                Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(state, "state");
                this.title = title;
                this.description = description;
                this.image = image;
                this.ctaLabel = ctaLabel;
                this.url = url;
                this.state = state;
            }

            /* renamed from: getTitle-JxLJQgU, reason: not valid java name */
            public final String m19272getTitleJxLJQgU() {
                return this.title;
            }

            /* renamed from: getDescription-JxLJQgU, reason: not valid java name */
            public final String m19271getDescriptionJxLJQgU() {
                return this.description;
            }

            public final ImageModel getImage() {
                return this.image;
            }

            /* renamed from: getCtaLabel-JxLJQgU, reason: not valid java name */
            public final String m19270getCtaLabelJxLJQgU() {
                return this.ctaLabel;
            }

            public final String getUrl() {
                return this.url;
            }

            @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel
            public XOUIStateModel<Unit> getState() {
                return this.state;
            }
        }

        /* compiled from: XODiscoveryHomeUIModel.kt */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0088\u0001\u0004¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CollectionGroup;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", "", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Item;", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;", "constructor-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;)Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;", "getModel", "()Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;", "state", "Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "getState-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;)Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class CollectionGroup implements SectionUIModel<List<? extends XOCollectionGroupUIModel.Item>> {
            private final XOCollectionGroupUIModel model;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ CollectionGroup m19250boximpl(XOCollectionGroupUIModel xOCollectionGroupUIModel) {
                return new CollectionGroup(xOCollectionGroupUIModel);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static XOCollectionGroupUIModel m19251constructorimpl(XOCollectionGroupUIModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return model;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19252equalsimpl(XOCollectionGroupUIModel xOCollectionGroupUIModel, Object obj) {
                return (obj instanceof CollectionGroup) && Intrinsics.areEqual(xOCollectionGroupUIModel, ((CollectionGroup) obj).m19257unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19253equalsimpl0(XOCollectionGroupUIModel xOCollectionGroupUIModel, XOCollectionGroupUIModel xOCollectionGroupUIModel2) {
                return Intrinsics.areEqual(xOCollectionGroupUIModel, xOCollectionGroupUIModel2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19255hashCodeimpl(XOCollectionGroupUIModel xOCollectionGroupUIModel) {
                return xOCollectionGroupUIModel.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19256toStringimpl(XOCollectionGroupUIModel xOCollectionGroupUIModel) {
                return "CollectionGroup(model=" + xOCollectionGroupUIModel + ")";
            }

            public boolean equals(Object obj) {
                return m19252equalsimpl(this.model, obj);
            }

            public int hashCode() {
                return m19255hashCodeimpl(this.model);
            }

            public String toString() {
                return m19256toStringimpl(this.model);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ XOCollectionGroupUIModel m19257unboximpl() {
                return this.model;
            }

            private /* synthetic */ CollectionGroup(XOCollectionGroupUIModel xOCollectionGroupUIModel) {
                this.model = xOCollectionGroupUIModel;
            }

            public final XOCollectionGroupUIModel getModel() {
                return this.model;
            }

            /* renamed from: getState-impl, reason: not valid java name */
            public static XOUIStateModel<List<XOCollectionGroupUIModel.Item>> m19254getStateimpl(XOCollectionGroupUIModel xOCollectionGroupUIModel) {
                return xOCollectionGroupUIModel.getState();
            }

            @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel
            public XOUIStateModel<List<? extends XOCollectionGroupUIModel.Item>> getState() {
                return m19254getStateimpl(this.model);
            }
        }
    }
}
