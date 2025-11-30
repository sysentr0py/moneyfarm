package com.moneyfarm.domain.http;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: RetryPolicy.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/http/RetryPolicy;", "", "attempts", "", "<init>", "(I)V", "getAttempts", "()I", "Never", "Of", "Lcom/moneyfarm/domain/http/RetryPolicy$Never;", "Lcom/moneyfarm/domain/http/RetryPolicy$Of;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class RetryPolicy {
    private final int attempts;

    public /* synthetic */ RetryPolicy(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private RetryPolicy(int i) {
        this.attempts = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Attempts must be a positive value, you passed " + i).toString());
    }

    public final int getAttempts() {
        return this.attempts;
    }

    /* compiled from: RetryPolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/http/RetryPolicy$Never;", "Lcom/moneyfarm/domain/http/RetryPolicy;", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Never extends RetryPolicy {
        public static final Never INSTANCE = new Never();

        private Never() {
            super(0, null);
        }
    }

    /* compiled from: RetryPolicy.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/http/RetryPolicy$Of;", "Lcom/moneyfarm/domain/http/RetryPolicy;", "attempt", "", "<init>", "(I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Of extends RetryPolicy {
        public Of(int i) {
            super(i, null);
        }
    }
}
