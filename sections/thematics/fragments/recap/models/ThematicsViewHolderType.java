package com.moneyfarm.sections.thematics.fragments.recap.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ThematicsViewHolderType.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;", "", "viewType", "", "<init>", "(I)V", "getViewType", "()I", "Header", "AssetBreakdown", "Performance", "ComponentsBreakdown", "Other", "SuitabilityError", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$AssetBreakdown;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$ComponentsBreakdown;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$Header;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$Other;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$Performance;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$SuitabilityError;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class ThematicsViewHolderType {
    public static final int $stable = 0;
    private final int viewType;

    public /* synthetic */ ThematicsViewHolderType(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* compiled from: ThematicsViewHolderType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$Header;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Header extends ThematicsViewHolderType {
        public static final int $stable = 0;
        public static final Header INSTANCE = new Header();

        private Header() {
            super(11, null);
        }
    }

    private ThematicsViewHolderType(int i) {
        this.viewType = i;
    }

    public final int getViewType() {
        return this.viewType;
    }

    /* compiled from: ThematicsViewHolderType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$AssetBreakdown;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class AssetBreakdown extends ThematicsViewHolderType {
        public static final int $stable = 0;
        public static final AssetBreakdown INSTANCE = new AssetBreakdown();

        private AssetBreakdown() {
            super(12, null);
        }
    }

    /* compiled from: ThematicsViewHolderType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$Performance;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Performance extends ThematicsViewHolderType {
        public static final int $stable = 0;
        public static final Performance INSTANCE = new Performance();

        private Performance() {
            super(13, null);
        }
    }

    /* compiled from: ThematicsViewHolderType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$ComponentsBreakdown;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ComponentsBreakdown extends ThematicsViewHolderType {
        public static final int $stable = 0;
        public static final ComponentsBreakdown INSTANCE = new ComponentsBreakdown();

        private ComponentsBreakdown() {
            super(14, null);
        }
    }

    /* compiled from: ThematicsViewHolderType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$Other;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Other extends ThematicsViewHolderType {
        public static final int $stable = 0;
        public static final Other INSTANCE = new Other();

        private Other() {
            super(15, null);
        }
    }

    /* compiled from: ThematicsViewHolderType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType$SuitabilityError;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsViewHolderType;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SuitabilityError extends ThematicsViewHolderType {
        public static final int $stable = 0;
        public static final SuitabilityError INSTANCE = new SuitabilityError();

        private SuitabilityError() {
            super(16, null);
        }
    }
}
