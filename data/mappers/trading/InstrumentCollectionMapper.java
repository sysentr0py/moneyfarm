package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper;
import com.moneyfarm.data.publicApi.instruments.AssetType;
import com.moneyfarm.data.publicApi.trading.InstrumentCollection;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: InstrumentCollectionMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/InstrumentCollectionMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection;", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "instrumentAssetTypeMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentCollectionMapper implements Mapper<InstrumentCollection, InstrumentCollectionEntity> {
    private final InstrumentAssetTypeMapper instrumentAssetTypeMapper;

    /* compiled from: InstrumentCollectionMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[InstrumentCollection.Type.values().length];
            try {
                iArr[InstrumentCollection.Type.Curated.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentCollection.Type.MarketDataDriven.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InstrumentCollection.Type.ManuallySelected.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InstrumentCollection.Icon.ColourMode.values().length];
            try {
                iArr2[InstrumentCollection.Icon.ColourMode.Tint.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[InstrumentCollection.Icon.ColourMode.Raw.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InstrumentCollection.Details.Category.values().length];
            try {
                iArr3[InstrumentCollection.Details.Category.Sector.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[InstrumentCollection.Details.Category.Geography.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public InstrumentCollectionMapper(InstrumentAssetTypeMapper instrumentAssetTypeMapper) {
        Intrinsics.checkNotNullParameter(instrumentAssetTypeMapper, "instrumentAssetTypeMapper");
        this.instrumentAssetTypeMapper = instrumentAssetTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentCollectionEntity mapFrom(InstrumentCollection from) {
        InstrumentCollectionEntity.Type type;
        InstrumentCollectionEntity.Icon icon;
        InstrumentCollectionEntity.Icon.ColourMode colourMode;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        String name = from.getName();
        List<AssetType> assetTypes = from.getAssetTypes();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(assetTypes, 10));
        Iterator<T> it = assetTypes.iterator();
        while (it.hasNext()) {
            arrayList.add(this.instrumentAssetTypeMapper.mapFrom((AssetType) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        InstrumentCollection.Type type2 = from.getType();
        int i = type2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type2.ordinal()];
        if (i == -1) {
            type = InstrumentCollectionEntity.Type.Unknown;
        } else if (i == 1) {
            type = InstrumentCollectionEntity.Type.Curated;
        } else if (i == 2) {
            type = InstrumentCollectionEntity.Type.MarketDataDriven;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            type = InstrumentCollectionEntity.Type.ManuallySelected;
        }
        String description = from.getDescription();
        InstrumentCollection.Icon icon2 = from.getIcon();
        Object obj = null;
        if (icon2 != null) {
            String url = icon2.getUrl();
            int i2 = WhenMappings.$EnumSwitchMapping$1[icon2.getColourMode().ordinal()];
            if (i2 == 1) {
                colourMode = InstrumentCollectionEntity.Icon.ColourMode.Tint;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                colourMode = InstrumentCollectionEntity.Icon.ColourMode.Raw;
            }
            icon = new InstrumentCollectionEntity.Icon(url, colourMode);
        } else {
            icon = null;
        }
        Integer instrumentCount = from.getInstrumentCount();
        InstrumentCollection.Details details = from.getDetails();
        InstrumentCollection.Details.Category category = details != null ? details.getCategory() : null;
        int i3 = category == null ? -1 : WhenMappings.$EnumSwitchMapping$2[category.ordinal()];
        if (i3 != -1) {
            int i4 = 0;
            if (i3 == 1) {
                String field = from.getDetails().getField();
                Object[] values = InstrumentCollectionEntity.GroupCriteria.Sector.values();
                int length = values.length;
                while (true) {
                    if (i4 >= length) {
                        break;
                    }
                    Object obj2 = values[i4];
                    InstrumentCollectionEntity.GroupCriteria.Sector sector = (Enum) obj2;
                    if (field != null && StringsKt.equals(field, sector.getKey(), true)) {
                        obj = obj2;
                        break;
                    }
                    i4++;
                }
                obj = (Enum) obj;
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                String field2 = from.getDetails().getField();
                Object[] values2 = InstrumentCollectionEntity.GroupCriteria.Geography.values();
                int length2 = values2.length;
                while (true) {
                    if (i4 >= length2) {
                        break;
                    }
                    Object obj3 = values2[i4];
                    InstrumentCollectionEntity.GroupCriteria.Geography geography = (Enum) obj3;
                    if (field2 != null && StringsKt.equals(field2, geography.getKey(), true)) {
                        obj = obj3;
                        break;
                    }
                    i4++;
                }
                obj = (Enum) obj;
            }
        }
        return new InstrumentCollectionEntity(id, name, arrayList2, type, description, icon, instrumentCount, (InstrumentCollectionEntity.GroupCriteria) obj);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentCollection mapTo(InstrumentCollectionEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("This mapper is unsupported");
    }
}
