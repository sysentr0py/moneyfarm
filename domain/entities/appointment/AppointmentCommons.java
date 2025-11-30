package com.moneyfarm.domain.entities.appointment;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AppointmentCommons.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons;", "", "<init>", "()V", "Category", "Type", "HostType", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AppointmentCommons {
    public static final AppointmentCommons INSTANCE = new AppointmentCommons();

    private AppointmentCommons() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AppointmentCommons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Category;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "AdvisoryCall", "CustomerInfo", "FirstCall", "GenericInfo", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Category {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Category[] $VALUES;
        public static final Category Unknown = new Category("Unknown", 0);
        public static final Category AdvisoryCall = new Category("AdvisoryCall", 1);
        public static final Category CustomerInfo = new Category("CustomerInfo", 2);
        public static final Category FirstCall = new Category("FirstCall", 3);
        public static final Category GenericInfo = new Category("GenericInfo", 4);

        private static final /* synthetic */ Category[] $values() {
            return new Category[]{Unknown, AdvisoryCall, CustomerInfo, FirstCall, GenericInfo};
        }

        public static EnumEntries<Category> getEntries() {
            return $ENTRIES;
        }

        public static Category valueOf(String str) {
            return (Category) Enum.valueOf(Category.class, str);
        }

        public static Category[] values() {
            return (Category[]) $VALUES.clone();
        }

        private Category(String str, int i) {
        }

        static {
            Category[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AppointmentCommons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Phone", "Video", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type Unknown = new Type("Unknown", 0);
        public static final Type Phone = new Type("Phone", 1);
        public static final Type Video = new Type("Video", 2);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Unknown, Phone, Video};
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AppointmentCommons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$HostType;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Consultant", "Team", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class HostType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ HostType[] $VALUES;
        public static final HostType Unknown = new HostType("Unknown", 0);
        public static final HostType Consultant = new HostType("Consultant", 1);
        public static final HostType Team = new HostType("Team", 2);

        private static final /* synthetic */ HostType[] $values() {
            return new HostType[]{Unknown, Consultant, Team};
        }

        public static EnumEntries<HostType> getEntries() {
            return $ENTRIES;
        }

        public static HostType valueOf(String str) {
            return (HostType) Enum.valueOf(HostType.class, str);
        }

        public static HostType[] values() {
            return (HostType[]) $VALUES.clone();
        }

        private HostType(String str, int i) {
        }

        static {
            HostType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
