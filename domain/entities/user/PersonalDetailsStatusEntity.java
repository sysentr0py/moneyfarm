package com.moneyfarm.domain.entities.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonalDetailsStatusEntity.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity;", "", "NotRequired", "RequiredFlow", "Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity$NotRequired;", "Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity$RequiredFlow;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PersonalDetailsStatusEntity {

    /* compiled from: PersonalDetailsStatusEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity$NotRequired;", "Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity;", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class NotRequired implements PersonalDetailsStatusEntity {
        public static final NotRequired INSTANCE = new NotRequired();

        private NotRequired() {
        }
    }

    /* compiled from: PersonalDetailsStatusEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity$RequiredFlow;", "Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity;", "startingFlowId", "", "startingStepId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStartingFlowId", "()Ljava/lang/String;", "getStartingStepId", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RequiredFlow implements PersonalDetailsStatusEntity {
        private final String startingFlowId;
        private final String startingStepId;

        public RequiredFlow(String startingFlowId, String startingStepId) {
            Intrinsics.checkNotNullParameter(startingFlowId, "startingFlowId");
            Intrinsics.checkNotNullParameter(startingStepId, "startingStepId");
            this.startingFlowId = startingFlowId;
            this.startingStepId = startingStepId;
        }

        public final String getStartingFlowId() {
            return this.startingFlowId;
        }

        public final String getStartingStepId() {
            return this.startingStepId;
        }
    }
}
