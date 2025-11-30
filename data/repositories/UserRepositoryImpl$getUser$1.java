package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserRepositoryImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.UserRepositoryImpl", f = "UserRepositoryImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18}, l = {89, 90, 91, 92, 93, 94, 95, 96, 98, b.n, 114, 118, 122, WebSocketProtocol.PAYLOAD_SHORT, 130, 134, 136, 137, 139}, m = "getUser", n = {"trace", "job", "scope", "trace", "job", "scope", "userDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred", "trace", "job", "scope", "userDeferred", "personalDetailsDeferred", "loginDetailsDeferred", "contactsDeferred", "investorProfileDeferred", "financialSummaryDeferred", "customerSegmentDeferred", "customerPackageDeferred"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10"})
/* loaded from: classes9.dex */
public final class UserRepositoryImpl$getUser$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepositoryImpl$getUser$1(UserRepositoryImpl userRepositoryImpl, Continuation<? super UserRepositoryImpl$getUser$1> continuation) {
        super(continuation);
        this.this$0 = userRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getUser(this);
    }
}
