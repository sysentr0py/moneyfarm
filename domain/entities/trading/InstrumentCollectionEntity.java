package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentCollectionEntity.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0003123BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jl\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u000eHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00064"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "", "id", "", "name", "assetTypes", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "type", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Type;", "description", "icon", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon;", "instrumentCount", "", "groupCriteria", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Type;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria;)V", "getId", "()Ljava/lang/String;", "getName", "getAssetTypes", "()Ljava/util/List;", "getType", "()Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Type;", "getDescription", "getIcon", "()Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon;", "getInstrumentCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGroupCriteria", "()Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Type;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria;)Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "GroupCriteria", "Type", "Icon", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class InstrumentCollectionEntity {
    private final List<AssetTypeEntity> assetTypes;
    private final String description;
    private final GroupCriteria groupCriteria;
    private final Icon icon;
    private final String id;
    private final Integer instrumentCount;
    private final String name;
    private final Type type;

    public static /* synthetic */ InstrumentCollectionEntity copy$default(InstrumentCollectionEntity instrumentCollectionEntity, String str, String str2, List list, Type type, String str3, Icon icon, Integer num, GroupCriteria groupCriteria, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrumentCollectionEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = instrumentCollectionEntity.name;
        }
        if ((i & 4) != 0) {
            list = instrumentCollectionEntity.assetTypes;
        }
        if ((i & 8) != 0) {
            type = instrumentCollectionEntity.type;
        }
        if ((i & 16) != 0) {
            str3 = instrumentCollectionEntity.description;
        }
        if ((i & 32) != 0) {
            icon = instrumentCollectionEntity.icon;
        }
        if ((i & 64) != 0) {
            num = instrumentCollectionEntity.instrumentCount;
        }
        if ((i & 128) != 0) {
            groupCriteria = instrumentCollectionEntity.groupCriteria;
        }
        Integer num2 = num;
        GroupCriteria groupCriteria2 = groupCriteria;
        String str4 = str3;
        Icon icon2 = icon;
        return instrumentCollectionEntity.copy(str, str2, list, type, str4, icon2, num2, groupCriteria2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<AssetTypeEntity> component3() {
        return this.assetTypes;
    }

    /* renamed from: component4, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component6, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getInstrumentCount() {
        return this.instrumentCount;
    }

    /* renamed from: component8, reason: from getter */
    public final GroupCriteria getGroupCriteria() {
        return this.groupCriteria;
    }

    public final InstrumentCollectionEntity copy(String id, String name, List<? extends AssetTypeEntity> assetTypes, Type type, String description, Icon icon, Integer instrumentCount, GroupCriteria groupCriteria) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(assetTypes, "assetTypes");
        Intrinsics.checkNotNullParameter(type, "type");
        return new InstrumentCollectionEntity(id, name, assetTypes, type, description, icon, instrumentCount, groupCriteria);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentCollectionEntity)) {
            return false;
        }
        InstrumentCollectionEntity instrumentCollectionEntity = (InstrumentCollectionEntity) other;
        return Intrinsics.areEqual(this.id, instrumentCollectionEntity.id) && Intrinsics.areEqual(this.name, instrumentCollectionEntity.name) && Intrinsics.areEqual(this.assetTypes, instrumentCollectionEntity.assetTypes) && this.type == instrumentCollectionEntity.type && Intrinsics.areEqual(this.description, instrumentCollectionEntity.description) && Intrinsics.areEqual(this.icon, instrumentCollectionEntity.icon) && Intrinsics.areEqual(this.instrumentCount, instrumentCollectionEntity.instrumentCount) && Intrinsics.areEqual(this.groupCriteria, instrumentCollectionEntity.groupCriteria);
    }

    public int hashCode() {
        int hashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.assetTypes.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str = this.description;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Icon icon = this.icon;
        int hashCode3 = (hashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        Integer num = this.instrumentCount;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        GroupCriteria groupCriteria = this.groupCriteria;
        return hashCode4 + (groupCriteria != null ? groupCriteria.hashCode() : 0);
    }

    public String toString() {
        return "InstrumentCollectionEntity(id=" + this.id + ", name=" + this.name + ", assetTypes=" + this.assetTypes + ", type=" + this.type + ", description=" + this.description + ", icon=" + this.icon + ", instrumentCount=" + this.instrumentCount + ", groupCriteria=" + this.groupCriteria + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentCollectionEntity(String id, String name, List<? extends AssetTypeEntity> assetTypes, Type type, String str, Icon icon, Integer num, GroupCriteria groupCriteria) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(assetTypes, "assetTypes");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.name = name;
        this.assetTypes = assetTypes;
        this.type = type;
        this.description = str;
        this.icon = icon;
        this.instrumentCount = num;
        this.groupCriteria = groupCriteria;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<AssetTypeEntity> getAssetTypes() {
        return this.assetTypes;
    }

    public final Type getType() {
        return this.type;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Integer getInstrumentCount() {
        return this.instrumentCount;
    }

    public final GroupCriteria getGroupCriteria() {
        return this.groupCriteria;
    }

    /* compiled from: InstrumentCollectionEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria;", "", "Sector", "Geography", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Geography;", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Sector;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface GroupCriteria {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: InstrumentCollectionEntity.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Sector;", "Lcom/moneyfarm/domain/KeyEnum;", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ConsumerCyclicals", "Energy", "Finance", "ConsumerNonCyclicals", "Industrials", "NonEnergyMaterials", "Technology", "Telecommunications", "Utilities", "NonCorporate", "Other", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Sector implements KeyEnum, GroupCriteria {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Sector[] $VALUES;
            private final String key;
            public static final Sector ConsumerCyclicals = new Sector("ConsumerCyclicals", 0, "consumer-cyclicals");
            public static final Sector Energy = new Sector("Energy", 1, "energy");
            public static final Sector Finance = new Sector("Finance", 2, "finance");
            public static final Sector ConsumerNonCyclicals = new Sector("ConsumerNonCyclicals", 3, "consumer-non-cyclicals");
            public static final Sector Industrials = new Sector("Industrials", 4, "industrials");
            public static final Sector NonEnergyMaterials = new Sector("NonEnergyMaterials", 5, "non-energy-materials");
            public static final Sector Technology = new Sector("Technology", 6, "technology");
            public static final Sector Telecommunications = new Sector("Telecommunications", 7, "telecommunications");
            public static final Sector Utilities = new Sector("Utilities", 8, "utilities");
            public static final Sector NonCorporate = new Sector("NonCorporate", 9, "non-corporate");
            public static final Sector Other = new Sector("Other", 10, Request.JsonKeys.OTHER);

            private static final /* synthetic */ Sector[] $values() {
                return new Sector[]{ConsumerCyclicals, Energy, Finance, ConsumerNonCyclicals, Industrials, NonEnergyMaterials, Technology, Telecommunications, Utilities, NonCorporate, Other};
            }

            public static EnumEntries<Sector> getEntries() {
                return $ENTRIES;
            }

            public static Sector valueOf(String str) {
                return (Sector) Enum.valueOf(Sector.class, str);
            }

            public static Sector[] values() {
                return (Sector[]) $VALUES.clone();
            }

            private Sector(String str, int i, String str2) {
                this.key = str2;
            }

            @Override // com.moneyfarm.domain.KeyEnum
            public String getKey() {
                return this.key;
            }

            static {
                Sector[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: InstrumentCollectionEntity.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Geography;", "Lcom/moneyfarm/domain/KeyEnum;", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "China", "EmergingExChina", "Eurozone", "Global", "Japan", "OtherDeveloped", "UnitedKingdom", "UnitedStates", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Geography implements KeyEnum, GroupCriteria {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Geography[] $VALUES;
            public static final Geography China = new Geography("China", 0, "china");
            public static final Geography EmergingExChina = new Geography("EmergingExChina", 1, "emerging");
            public static final Geography Eurozone = new Geography("Eurozone", 2, "eurozone");
            public static final Geography Global = new Geography("Global", 3, "global");
            public static final Geography Japan = new Geography("Japan", 4, "japan");
            public static final Geography OtherDeveloped = new Geography("OtherDeveloped", 5, "other-developed");
            public static final Geography UnitedKingdom = new Geography("UnitedKingdom", 6, "united-kingdom");
            public static final Geography UnitedStates = new Geography("UnitedStates", 7, "united-states");
            private final String key;

            private static final /* synthetic */ Geography[] $values() {
                return new Geography[]{China, EmergingExChina, Eurozone, Global, Japan, OtherDeveloped, UnitedKingdom, UnitedStates};
            }

            public static EnumEntries<Geography> getEntries() {
                return $ENTRIES;
            }

            public static Geography valueOf(String str) {
                return (Geography) Enum.valueOf(Geography.class, str);
            }

            public static Geography[] values() {
                return (Geography[]) $VALUES.clone();
            }

            private Geography(String str, int i, String str2) {
                this.key = str2;
            }

            @Override // com.moneyfarm.domain.KeyEnum
            public String getKey() {
                return this.key;
            }

            static {
                Geography[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InstrumentCollectionEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Curated", "MarketDataDriven", "ManuallySelected", "Unknown", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type Curated = new Type("Curated", 0);
        public static final Type MarketDataDriven = new Type("MarketDataDriven", 1);
        public static final Type ManuallySelected = new Type("ManuallySelected", 2);
        public static final Type Unknown = new Type("Unknown", 3);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Curated, MarketDataDriven, ManuallySelected, Unknown};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        private Type(String str, int i) {
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: InstrumentCollectionEntity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon;", "", "url", "", "colourMode", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon$ColourMode;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon$ColourMode;)V", "getUrl", "()Ljava/lang/String;", "getColourMode", "()Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon$ColourMode;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "ColourMode", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Icon {
        private final ColourMode colourMode;
        private final String url;

        public static /* synthetic */ Icon copy$default(Icon icon, String str, ColourMode colourMode, int i, Object obj) {
            if ((i & 1) != 0) {
                str = icon.url;
            }
            if ((i & 2) != 0) {
                colourMode = icon.colourMode;
            }
            return icon.copy(str, colourMode);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final ColourMode getColourMode() {
            return this.colourMode;
        }

        public final Icon copy(String url, ColourMode colourMode) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(colourMode, "colourMode");
            return new Icon(url, colourMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.areEqual(this.url, icon.url) && this.colourMode == icon.colourMode;
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.colourMode.hashCode();
        }

        public String toString() {
            return "Icon(url=" + this.url + ", colourMode=" + this.colourMode + ")";
        }

        public Icon(String url, ColourMode colourMode) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(colourMode, "colourMode");
            this.url = url;
            this.colourMode = colourMode;
        }

        public final ColourMode getColourMode() {
            return this.colourMode;
        }

        public final String getUrl() {
            return this.url;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: InstrumentCollectionEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$Icon$ColourMode;", "", "<init>", "(Ljava/lang/String;I)V", "Tint", "Raw", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class ColourMode {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ColourMode[] $VALUES;
            public static final ColourMode Tint = new ColourMode("Tint", 0);
            public static final ColourMode Raw = new ColourMode("Raw", 1);

            private static final /* synthetic */ ColourMode[] $values() {
                return new ColourMode[]{Tint, Raw};
            }

            public static EnumEntries<ColourMode> getEntries() {
                return $ENTRIES;
            }

            public static ColourMode valueOf(String str) {
                return (ColourMode) Enum.valueOf(ColourMode.class, str);
            }

            public static ColourMode[] values() {
                return (ColourMode[]) $VALUES.clone();
            }

            static {
                ColourMode[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private ColourMode(String str, int i) {
            }
        }
    }
}
