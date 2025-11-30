package com.moneyfarm.sections.dashboard.explore;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.dashboard.explore.ExploreViewModel;
import com.moneyfarm.sections.dashboard.shared.models.ExploreCustomHeaderRow;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ExploreViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.explore.ExploreViewModel$fetchContents$1", f = "ExploreViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {101, 102, 103, 104, b.o, b.p}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ExploreViewModel$fetchContents$1$2", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243", SentryBaseEvent.JsonKeys.USER, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ExploreViewModel$fetchContents$1$2", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243", SentryBaseEvent.JsonKeys.USER, "accounts", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ExploreViewModel$fetchContents$1$2", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243", SentryBaseEvent.JsonKeys.USER, "accounts", ECommerceParamNames.PRODUCTS, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ExploreViewModel$fetchContents$1$2", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243", SentryBaseEvent.JsonKeys.USER, "accounts", ECommerceParamNames.PRODUCTS, "$this$update$iv", "prevValue$iv", "currentState", "applications", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ExploreViewModel$fetchContents$1$2", "$i$f$update", "$i$a$-update-ExploreViewModel$fetchContents$1$2$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243", SentryBaseEvent.JsonKeys.USER, "accounts", ECommerceParamNames.PRODUCTS, "$this$update$iv", "prevValue$iv", "currentState", "applications", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ExploreViewModel$fetchContents$1$2", "$i$f$update", "$i$a$-update-ExploreViewModel$fetchContents$1$2$1"}, s = {"L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "L$3", "L$4", "L$6", "I$0", "I$1", "I$2", "I$3", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"})
/* loaded from: classes10.dex */
public final class ExploreViewModel$fetchContents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ExploreCustomHeaderRow $customHeaderRow;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ ExploreViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExploreViewModel$fetchContents$1(ExploreViewModel exploreViewModel, Context context, ExploreCustomHeaderRow exploreCustomHeaderRow, Continuation<? super ExploreViewModel$fetchContents$1> continuation) {
        super(2, continuation);
        this.this$0 = exploreViewModel;
        this.$context = context;
        this.$customHeaderRow = exploreCustomHeaderRow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExploreViewModel$fetchContents$1(this.this$0, this.$context, this.$customHeaderRow, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExploreViewModel$fetchContents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0008. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0179: MOVE (r2 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:155:0x0179 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x017d: MOVE (r2 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:153:0x017d */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x044f A[Catch: all -> 0x00fc, RaiseCancellationException -> 0x0101, TRY_LEAVE, TryCatch #22 {RaiseCancellationException -> 0x0101, all -> 0x00fc, blocks: (B:8:0x0063, B:11:0x043a, B:13:0x044f, B:67:0x00d3), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0314 A[Catch: all -> 0x04a1, RaiseCancellationException -> 0x04a5, TryCatch #23 {RaiseCancellationException -> 0x04a5, all -> 0x04a1, blocks: (B:72:0x030e, B:74:0x0314, B:75:0x032b, B:77:0x0321, B:79:0x0325, B:80:0x049b, B:81:0x04a0, B:89:0x02eb), top: B:88:0x02eb }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0321 A[Catch: all -> 0x04a1, RaiseCancellationException -> 0x04a5, TryCatch #23 {RaiseCancellationException -> 0x04a5, all -> 0x04a1, blocks: (B:72:0x030e, B:74:0x0314, B:75:0x032b, B:77:0x0321, B:79:0x0325, B:80:0x049b, B:81:0x04a0, B:89:0x02eb), top: B:88:0x02eb }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x030a  */
    /* JADX WARN: Type inference failed for: r6v8, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r7v14, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r7v9, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v18, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r9v18, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x041d -> B:10:0x0082). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        Either.Left left;
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableStateFlow mutableStateFlow2;
        DefaultRaise defaultRaise4;
        UserDataSource userDataSource;
        Object user;
        ExploreViewModel exploreViewModel;
        Context context;
        ExploreCustomHeaderRow exploreCustomHeaderRow;
        DefaultRaise defaultRaise5;
        DefaultRaise defaultRaise6;
        int i;
        int i2;
        int i3;
        int i4;
        UserEntity userEntity;
        UserDataSource userDataSource2;
        Object accountsNotBlocking;
        ExploreViewModel exploreViewModel2;
        Context context2;
        ExploreCustomHeaderRow exploreCustomHeaderRow2;
        DefaultRaise defaultRaise7;
        UserDataSource userDataSource3;
        Object availableProducts;
        ExploreViewModel exploreViewModel3;
        Context context3;
        ExploreCustomHeaderRow exploreCustomHeaderRow3;
        DefaultRaise defaultRaise8;
        UserEntity userEntity2;
        List<AccountEntity> list;
        Raise raise;
        List<ProductsEntity.Product> products;
        UserDataSource userDataSource4;
        DefaultRaise defaultRaise9;
        Object activePortfolioApplications;
        Raise raise2;
        ExploreCustomHeaderRow exploreCustomHeaderRow4;
        Context context4;
        ExploreViewModel exploreViewModel4;
        Either either;
        Object value2;
        List list2;
        MutableStateFlow mutableStateFlow3;
        int i5;
        DefaultRaise defaultRaise10;
        Raise raise3;
        List<AccountEntity> list3;
        int i6;
        int i7;
        int i8;
        ExploreViewModel exploreViewModel5;
        MutableStateFlow mutableStateFlow4;
        ExploreCustomHeaderRow exploreCustomHeaderRow5;
        Context context5;
        UserEntity userEntity3;
        List<ProductsEntity.Product> list4;
        int i9;
        int i10;
        DefaultRaise defaultRaise11;
        int i11;
        int i12;
        MutableStateFlow mutableStateFlow5;
        int i13;
        Object obj2;
        Object obj3;
        ViewHolderState viewHolderState;
        List list5;
        int i14;
        List<ProductsEntity.Product> list6;
        int i15;
        ExploreViewModel.UIState uIState;
        List list7;
        DefaultRaise defaultRaise12;
        List list8;
        int i16;
        ViewHolderState viewHolderState2;
        int i17;
        int i18;
        int i19;
        Object productInterests;
        List list9;
        Object obj4;
        int i20;
        ExploreViewModel.UIState uIState2;
        ExploreCustomHeaderRow exploreCustomHeaderRow6;
        List<AccountEntity> list10;
        UserEntity userEntity4;
        Context context6;
        ExploreViewModel exploreViewModel6;
        Raise raise4;
        int i21;
        DefaultRaise defaultRaise13;
        MutableStateFlow mutableStateFlow6;
        int i22;
        List list11;
        ViewHolderState viewHolderState3;
        List<ProductsEntity.Product> list12;
        DefaultRaise defaultRaise14;
        Object value3;
        Object obj5;
        ExploreViewModel.UIState uIState3;
        int i23;
        ViewHolderState viewHolderState4;
        int i24;
        List items;
        MutableStateFlow mutableStateFlow7;
        Object info;
        List list13;
        List list14;
        List list15;
        List faqs;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
            } catch (RaiseCancellationException e) {
                e = e;
                defaultRaise2 = defaultRaise13;
            } catch (Throwable th) {
                th = th;
                defaultRaise2 = defaultRaise13;
            }
        } catch (RaiseCancellationException e2) {
            e = e2;
            defaultRaise2 = defaultRaise3;
        } catch (Throwable th2) {
            th = th2;
            defaultRaise2 = defaultRaise;
        }
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mutableStateFlow2 = this.this$0.mContentsFlow;
                while (true) {
                    Object value4 = mutableStateFlow2.getValue();
                    if (mutableStateFlow2.compareAndSet(value4, ExploreViewModel.UIState.copy$default((ExploreViewModel.UIState) value4, null, null, null, null, null, null, ViewHolderState.LOADING, 63, null))) {
                        ExploreViewModel exploreViewModel7 = this.this$0;
                        Context context7 = this.$context;
                        ExploreCustomHeaderRow exploreCustomHeaderRow7 = this.$customHeaderRow;
                        DefaultRaise defaultRaise15 = new DefaultRaise(false);
                        try {
                            defaultRaise4 = defaultRaise15;
                            userDataSource = exploreViewModel7.userDataSource;
                            this.L$0 = exploreViewModel7;
                            this.L$1 = context7;
                            this.L$2 = exploreCustomHeaderRow7;
                            this.L$3 = defaultRaise15;
                            this.L$4 = defaultRaise4;
                            this.L$5 = defaultRaise4;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.I$2 = 0;
                            this.I$3 = 0;
                            this.label = 1;
                            user = userDataSource.getUser(this);
                        } catch (RaiseCancellationException e3) {
                            e = e3;
                            defaultRaise2 = defaultRaise15;
                            defaultRaise2.complete();
                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                            ExploreViewModel exploreViewModel8 = this.this$0;
                            if (left.isLeft()) {
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th3) {
                            th = th3;
                            defaultRaise2 = defaultRaise15;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        if (user != coroutine_suspended) {
                            exploreViewModel = exploreViewModel7;
                            context = context7;
                            exploreCustomHeaderRow = exploreCustomHeaderRow7;
                            defaultRaise2 = defaultRaise15;
                            defaultRaise5 = defaultRaise4;
                            defaultRaise6 = defaultRaise5;
                            i = 0;
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                            try {
                                userEntity = (UserEntity) defaultRaise5.bind((Either) user);
                                userDataSource2 = exploreViewModel.userDataSource;
                                this.L$0 = exploreViewModel;
                                this.L$1 = context;
                                this.L$2 = exploreCustomHeaderRow;
                                this.L$3 = defaultRaise2;
                                this.L$4 = defaultRaise6;
                                this.L$5 = defaultRaise6;
                                this.L$6 = userEntity;
                                this.I$0 = i4;
                                this.I$1 = i3;
                                this.I$2 = i2;
                                this.I$3 = i;
                                this.label = 2;
                                accountsNotBlocking = userDataSource2.getAccountsNotBlocking(this);
                            } catch (RaiseCancellationException e4) {
                                e = e4;
                                defaultRaise2.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                                ExploreViewModel exploreViewModel82 = this.this$0;
                                if (left.isLeft()) {
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th4) {
                                th = th4;
                                defaultRaise2.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            if (accountsNotBlocking == coroutine_suspended) {
                                exploreViewModel2 = exploreViewModel;
                                context2 = context;
                                exploreCustomHeaderRow2 = exploreCustomHeaderRow;
                                defaultRaise7 = defaultRaise6;
                                List<AccountEntity> accounts = isNotAttached.getAccounts((List) defaultRaise6.bind((Either) accountsNotBlocking));
                                userDataSource3 = exploreViewModel2.userDataSource;
                                List<ProductEntity> portfolioApplicationsEnabledProducts = DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts();
                                this.L$0 = exploreViewModel2;
                                this.L$1 = context2;
                                this.L$2 = exploreCustomHeaderRow2;
                                this.L$3 = defaultRaise2;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise7);
                                this.L$5 = defaultRaise7;
                                this.L$6 = userEntity;
                                this.L$7 = accounts;
                                this.I$0 = i4;
                                this.I$1 = i3;
                                this.I$2 = i2;
                                this.I$3 = i;
                                this.label = 3;
                                availableProducts = userDataSource3.getAvailableProducts(portfolioApplicationsEnabledProducts, this);
                                if (availableProducts != coroutine_suspended) {
                                    exploreViewModel3 = exploreViewModel2;
                                    context3 = context2;
                                    exploreCustomHeaderRow3 = exploreCustomHeaderRow2;
                                    defaultRaise8 = defaultRaise7;
                                    userEntity2 = userEntity;
                                    list = accounts;
                                    raise = defaultRaise8;
                                    try {
                                        products = ((ProductsEntity) raise.bind((Either) availableProducts)).getProducts();
                                        userDataSource4 = exploreViewModel3.userDataSource;
                                        List<ProductEntity> portfolioApplicationsEnabledProducts2 = DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts();
                                        this.L$0 = exploreViewModel3;
                                        this.L$1 = context3;
                                        this.L$2 = exploreCustomHeaderRow3;
                                        this.L$3 = defaultRaise2;
                                        defaultRaise9 = defaultRaise2;
                                        try {
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise8);
                                            this.L$5 = userEntity2;
                                            this.L$6 = list;
                                            this.L$7 = products;
                                            this.I$0 = i4;
                                            this.I$1 = i3;
                                            this.I$2 = i2;
                                            this.I$3 = i;
                                            this.label = 4;
                                            activePortfolioApplications = userDataSource4.getActivePortfolioApplications(portfolioApplicationsEnabledProducts2, this);
                                        } catch (RaiseCancellationException e5) {
                                            e = e5;
                                            defaultRaise2 = defaultRaise9;
                                            defaultRaise2.complete();
                                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                                            ExploreViewModel exploreViewModel822 = this.this$0;
                                            if (left.isLeft()) {
                                            }
                                            return Unit.INSTANCE;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            defaultRaise2 = defaultRaise9;
                                            defaultRaise2.complete();
                                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                        }
                                    } catch (RaiseCancellationException e6) {
                                        e = e6;
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                    if (activePortfolioApplications == coroutine_suspended) {
                                        raise2 = defaultRaise8;
                                        exploreCustomHeaderRow4 = exploreCustomHeaderRow3;
                                        context4 = context3;
                                        exploreViewModel4 = exploreViewModel3;
                                        either = (Either) activePortfolioApplications;
                                        if (!(either instanceof Either.Left)) {
                                            value2 = CollectionsKt.emptyList();
                                        } else {
                                            if (!(either instanceof Either.Right)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            value2 = ((Either.Right) either).getValue();
                                        }
                                        list2 = (List) value2;
                                        mutableStateFlow3 = exploreViewModel4.mContentsFlow;
                                        int i25 = i2;
                                        i5 = i;
                                        defaultRaise10 = defaultRaise9;
                                        raise3 = raise2;
                                        list3 = list;
                                        i6 = i4;
                                        i7 = i3;
                                        i8 = i25;
                                        exploreViewModel5 = exploreViewModel4;
                                        mutableStateFlow4 = mutableStateFlow3;
                                        exploreCustomHeaderRow5 = exploreCustomHeaderRow4;
                                        context5 = context4;
                                        userEntity3 = userEntity2;
                                        list4 = products;
                                        i9 = 0;
                                        try {
                                            try {
                                                value3 = mutableStateFlow4.getValue();
                                                obj5 = coroutine_suspended;
                                                uIState3 = (ExploreViewModel.UIState) value3;
                                                i23 = i9;
                                                viewHolderState4 = ViewHolderState.READY;
                                                i24 = i5;
                                                items = exploreViewModel5.getItems(userEntity3.getPlatform(), list3, list2, list4);
                                                this.L$0 = exploreViewModel5;
                                                this.L$1 = context5;
                                                this.L$2 = exploreCustomHeaderRow5;
                                                this.L$3 = defaultRaise10;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(raise3);
                                                this.L$5 = userEntity3;
                                                this.L$6 = list3;
                                                this.L$7 = list4;
                                                mutableStateFlow7 = mutableStateFlow4;
                                                this.L$8 = mutableStateFlow7;
                                                this.L$9 = value3;
                                                this.L$10 = uIState3;
                                                this.L$11 = list2;
                                                this.L$12 = viewHolderState4;
                                                this.L$13 = items;
                                                this.L$14 = null;
                                                this.I$0 = i6;
                                                this.I$1 = i7;
                                                this.I$2 = i8;
                                                this.I$3 = i24;
                                                this.I$4 = i23;
                                                this.I$5 = 0;
                                                this.label = 5;
                                                info = exploreViewModel5.getInfo(context5, this);
                                                list13 = list2;
                                            } catch (RaiseCancellationException e7) {
                                                e = e7;
                                                defaultRaise2 = defaultRaise14;
                                                defaultRaise2.complete();
                                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                                                ExploreViewModel exploreViewModel8222 = this.this$0;
                                                if (left.isLeft()) {
                                                }
                                                return Unit.INSTANCE;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                defaultRaise2 = defaultRaise14;
                                                defaultRaise2.complete();
                                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                            }
                                            defaultRaise14 = defaultRaise10;
                                        } catch (RaiseCancellationException e8) {
                                            e = e8;
                                            defaultRaise14 = defaultRaise10;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            defaultRaise14 = defaultRaise10;
                                        }
                                        if (info == obj5) {
                                            return obj5;
                                        }
                                        list7 = items;
                                        obj2 = value3;
                                        List<ProductsEntity.Product> list16 = list4;
                                        i14 = i6;
                                        list6 = list16;
                                        obj3 = obj5;
                                        i12 = i7;
                                        list5 = list13;
                                        mutableStateFlow5 = mutableStateFlow7;
                                        i15 = i8;
                                        defaultRaise11 = defaultRaise14;
                                        uIState = uIState3;
                                        obj = info;
                                        viewHolderState = viewHolderState4;
                                        i13 = i24;
                                        i10 = i23;
                                        i11 = 0;
                                        try {
                                            try {
                                                list8 = (List) obj;
                                                this.L$0 = exploreViewModel5;
                                                this.L$1 = context5;
                                                this.L$2 = exploreCustomHeaderRow5;
                                                this.L$3 = defaultRaise11;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(raise3);
                                                this.L$5 = userEntity3;
                                                this.L$6 = list3;
                                                this.L$7 = list6;
                                                this.L$8 = mutableStateFlow5;
                                                this.L$9 = obj2;
                                                this.L$10 = uIState;
                                                this.L$11 = list5;
                                                this.L$12 = viewHolderState;
                                                this.L$13 = list7;
                                                this.L$14 = list8;
                                                this.I$0 = i14;
                                                i16 = i12;
                                                this.I$1 = i16;
                                                viewHolderState2 = viewHolderState;
                                                int i26 = i15;
                                                this.I$2 = i26;
                                                i17 = i26;
                                                int i27 = i13;
                                                this.I$3 = i27;
                                                i18 = i27;
                                                i19 = i10;
                                                this.I$4 = i19;
                                                this.I$5 = i11;
                                                this.label = 6;
                                                productInterests = exploreViewModel5.getProductInterests(userEntity3, list3, list5, this);
                                                list9 = list5;
                                                obj4 = obj3;
                                            } catch (RaiseCancellationException e9) {
                                                e = e9;
                                                defaultRaise2 = defaultRaise12;
                                                defaultRaise2.complete();
                                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                                                ExploreViewModel exploreViewModel82222 = this.this$0;
                                                if (left.isLeft()) {
                                                }
                                                return Unit.INSTANCE;
                                            } catch (Throwable th9) {
                                                th = th9;
                                                defaultRaise2 = defaultRaise12;
                                                defaultRaise2.complete();
                                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                            }
                                            defaultRaise12 = defaultRaise11;
                                        } catch (RaiseCancellationException e10) {
                                            e = e10;
                                            defaultRaise12 = defaultRaise11;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            defaultRaise12 = defaultRaise11;
                                        }
                                        if (productInterests != obj4) {
                                            return obj4;
                                        }
                                        ExploreCustomHeaderRow exploreCustomHeaderRow8 = exploreCustomHeaderRow5;
                                        i20 = i16;
                                        uIState2 = uIState;
                                        exploreCustomHeaderRow6 = exploreCustomHeaderRow8;
                                        list10 = list3;
                                        userEntity4 = userEntity3;
                                        context6 = context5;
                                        exploreViewModel6 = exploreViewModel5;
                                        raise4 = raise3;
                                        i21 = i19;
                                        defaultRaise13 = defaultRaise12;
                                        mutableStateFlow6 = mutableStateFlow5;
                                        i22 = i14;
                                        list11 = list7;
                                        viewHolderState3 = viewHolderState2;
                                        list12 = list6;
                                        list14 = list8;
                                        list15 = (List) productInterests;
                                        faqs = exploreViewModel6.getFaqs();
                                        if (!mutableStateFlow6.compareAndSet(obj2, ExploreViewModel.UIState.copy$default(uIState2, null, exploreCustomHeaderRow6, list11, list14, list15, faqs, viewHolderState3, 1, null))) {
                                            Unit unit = Unit.INSTANCE;
                                            defaultRaise13.complete();
                                            left = new Either.Right(unit);
                                            ExploreViewModel exploreViewModel822222 = this.this$0;
                                            if (left.isLeft()) {
                                                mutableStateFlow = exploreViewModel822222.mContentsFlow;
                                                do {
                                                    value = mutableStateFlow.getValue();
                                                } while (!mutableStateFlow.compareAndSet(value, ExploreViewModel.UIState.copy$default((ExploreViewModel.UIState) value, null, null, null, null, null, null, ViewHolderState.ERROR, 63, null)));
                                            }
                                            return Unit.INSTANCE;
                                        }
                                        coroutine_suspended = obj4;
                                        i7 = i20;
                                        mutableStateFlow4 = mutableStateFlow6;
                                        i6 = i22;
                                        i9 = i21;
                                        list3 = list10;
                                        list2 = list9;
                                        defaultRaise10 = defaultRaise13;
                                        i5 = i18;
                                        list4 = list12;
                                        userEntity3 = userEntity4;
                                        context5 = context6;
                                        exploreViewModel5 = exploreViewModel6;
                                        raise3 = raise4;
                                        exploreCustomHeaderRow5 = exploreCustomHeaderRow6;
                                        i8 = i17;
                                        value3 = mutableStateFlow4.getValue();
                                        obj5 = coroutine_suspended;
                                        uIState3 = (ExploreViewModel.UIState) value3;
                                        i23 = i9;
                                        viewHolderState4 = ViewHolderState.READY;
                                        i24 = i5;
                                        items = exploreViewModel5.getItems(userEntity3.getPlatform(), list3, list2, list4);
                                        this.L$0 = exploreViewModel5;
                                        this.L$1 = context5;
                                        this.L$2 = exploreCustomHeaderRow5;
                                        this.L$3 = defaultRaise10;
                                        defaultRaise14 = defaultRaise10;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(raise3);
                                        this.L$5 = userEntity3;
                                        this.L$6 = list3;
                                        this.L$7 = list4;
                                        mutableStateFlow7 = mutableStateFlow4;
                                        this.L$8 = mutableStateFlow7;
                                        this.L$9 = value3;
                                        this.L$10 = uIState3;
                                        this.L$11 = list2;
                                        this.L$12 = viewHolderState4;
                                        this.L$13 = items;
                                        this.L$14 = null;
                                        this.I$0 = i6;
                                        this.I$1 = i7;
                                        this.I$2 = i8;
                                        this.I$3 = i24;
                                        this.I$4 = i23;
                                        this.I$5 = 0;
                                        this.label = 5;
                                        info = exploreViewModel5.getInfo(context5, this);
                                        list13 = list2;
                                        if (info == obj5) {
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                    mutableStateFlow2 = mutableStateFlow2;
                    coroutine_suspended = coroutine_suspended;
                }
            case 1:
                int i28 = this.I$3;
                int i29 = this.I$2;
                int i30 = this.I$1;
                int i31 = this.I$0;
                ?? r6 = (Raise) this.L$5;
                ?? r7 = (Raise) this.L$4;
                DefaultRaise defaultRaise16 = (DefaultRaise) this.L$3;
                ExploreCustomHeaderRow exploreCustomHeaderRow9 = (ExploreCustomHeaderRow) this.L$2;
                Context context8 = (Context) this.L$1;
                ExploreViewModel exploreViewModel9 = (ExploreViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i = i28;
                    defaultRaise2 = defaultRaise16;
                    defaultRaise5 = r6;
                    i4 = i31;
                    i3 = i30;
                    i2 = i29;
                    exploreViewModel = exploreViewModel9;
                    context = context8;
                    exploreCustomHeaderRow = exploreCustomHeaderRow9;
                    defaultRaise6 = r7;
                    user = obj;
                    userEntity = (UserEntity) defaultRaise5.bind((Either) user);
                    userDataSource2 = exploreViewModel.userDataSource;
                    this.L$0 = exploreViewModel;
                    this.L$1 = context;
                    this.L$2 = exploreCustomHeaderRow;
                    this.L$3 = defaultRaise2;
                    this.L$4 = defaultRaise6;
                    this.L$5 = defaultRaise6;
                    this.L$6 = userEntity;
                    this.I$0 = i4;
                    this.I$1 = i3;
                    this.I$2 = i2;
                    this.I$3 = i;
                    this.label = 2;
                    accountsNotBlocking = userDataSource2.getAccountsNotBlocking(this);
                    if (accountsNotBlocking == coroutine_suspended) {
                    }
                } catch (RaiseCancellationException e11) {
                    e = e11;
                    defaultRaise2 = defaultRaise16;
                    defaultRaise2.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    ExploreViewModel exploreViewModel8222222 = this.this$0;
                    if (left.isLeft()) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th11) {
                    th = th11;
                    defaultRaise2 = defaultRaise16;
                    defaultRaise2.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 2:
                int i32 = this.I$3;
                int i33 = this.I$2;
                int i34 = this.I$1;
                int i35 = this.I$0;
                UserEntity userEntity5 = (UserEntity) this.L$6;
                ?? r72 = (Raise) this.L$5;
                ?? r8 = (Raise) this.L$4;
                DefaultRaise defaultRaise17 = (DefaultRaise) this.L$3;
                ExploreCustomHeaderRow exploreCustomHeaderRow10 = (ExploreCustomHeaderRow) this.L$2;
                Context context9 = (Context) this.L$1;
                ExploreViewModel exploreViewModel10 = (ExploreViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i = i32;
                    defaultRaise2 = defaultRaise17;
                    defaultRaise6 = r72;
                    userEntity = userEntity5;
                    i4 = i35;
                    i3 = i34;
                    i2 = i33;
                    exploreViewModel2 = exploreViewModel10;
                    context2 = context9;
                    exploreCustomHeaderRow2 = exploreCustomHeaderRow10;
                    defaultRaise7 = r8;
                    accountsNotBlocking = obj;
                    List<AccountEntity> accounts2 = isNotAttached.getAccounts((List) defaultRaise6.bind((Either) accountsNotBlocking));
                    userDataSource3 = exploreViewModel2.userDataSource;
                    List<ProductEntity> portfolioApplicationsEnabledProducts3 = DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts();
                    this.L$0 = exploreViewModel2;
                    this.L$1 = context2;
                    this.L$2 = exploreCustomHeaderRow2;
                    this.L$3 = defaultRaise2;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise7);
                    this.L$5 = defaultRaise7;
                    this.L$6 = userEntity;
                    this.L$7 = accounts2;
                    this.I$0 = i4;
                    this.I$1 = i3;
                    this.I$2 = i2;
                    this.I$3 = i;
                    this.label = 3;
                    availableProducts = userDataSource3.getAvailableProducts(portfolioApplicationsEnabledProducts3, this);
                    if (availableProducts != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                } catch (RaiseCancellationException e12) {
                    e = e12;
                    defaultRaise2 = defaultRaise17;
                    defaultRaise2.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    ExploreViewModel exploreViewModel82222222 = this.this$0;
                    if (left.isLeft()) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th12) {
                    th = th12;
                    defaultRaise2 = defaultRaise17;
                    defaultRaise2.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            case 3:
                int i36 = this.I$3;
                int i37 = this.I$2;
                int i38 = this.I$1;
                int i39 = this.I$0;
                List<AccountEntity> list17 = (List) this.L$7;
                UserEntity userEntity6 = (UserEntity) this.L$6;
                raise = (Raise) this.L$5;
                ?? r9 = (Raise) this.L$4;
                DefaultRaise defaultRaise18 = (DefaultRaise) this.L$3;
                ExploreCustomHeaderRow exploreCustomHeaderRow11 = (ExploreCustomHeaderRow) this.L$2;
                Context context10 = (Context) this.L$1;
                ExploreViewModel exploreViewModel11 = (ExploreViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                i = i36;
                defaultRaise2 = defaultRaise18;
                userEntity2 = userEntity6;
                list = list17;
                i4 = i39;
                i3 = i38;
                i2 = i37;
                exploreViewModel3 = exploreViewModel11;
                context3 = context10;
                exploreCustomHeaderRow3 = exploreCustomHeaderRow11;
                defaultRaise8 = r9;
                availableProducts = obj;
                products = ((ProductsEntity) raise.bind((Either) availableProducts)).getProducts();
                userDataSource4 = exploreViewModel3.userDataSource;
                List<ProductEntity> portfolioApplicationsEnabledProducts22 = DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts();
                this.L$0 = exploreViewModel3;
                this.L$1 = context3;
                this.L$2 = exploreCustomHeaderRow3;
                this.L$3 = defaultRaise2;
                defaultRaise9 = defaultRaise2;
                this.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise8);
                this.L$5 = userEntity2;
                this.L$6 = list;
                this.L$7 = products;
                this.I$0 = i4;
                this.I$1 = i3;
                this.I$2 = i2;
                this.I$3 = i;
                this.label = 4;
                activePortfolioApplications = userDataSource4.getActivePortfolioApplications(portfolioApplicationsEnabledProducts22, this);
                if (activePortfolioApplications == coroutine_suspended) {
                }
                break;
            case 4:
                int i40 = this.I$3;
                int i41 = this.I$2;
                int i42 = this.I$1;
                int i43 = this.I$0;
                List<ProductsEntity.Product> list18 = (List) this.L$7;
                list = (List) this.L$6;
                UserEntity userEntity7 = (UserEntity) this.L$5;
                raise2 = (Raise) this.L$4;
                DefaultRaise defaultRaise19 = (DefaultRaise) this.L$3;
                exploreCustomHeaderRow4 = (ExploreCustomHeaderRow) this.L$2;
                context4 = (Context) this.L$1;
                exploreViewModel4 = (ExploreViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                defaultRaise9 = defaultRaise19;
                userEntity2 = userEntity7;
                products = list18;
                i4 = i43;
                i3 = i42;
                i2 = i41;
                i = i40;
                activePortfolioApplications = obj;
                either = (Either) activePortfolioApplications;
                if (!(either instanceof Either.Left)) {
                }
                list2 = (List) value2;
                mutableStateFlow3 = exploreViewModel4.mContentsFlow;
                int i252 = i2;
                i5 = i;
                defaultRaise10 = defaultRaise9;
                raise3 = raise2;
                list3 = list;
                i6 = i4;
                i7 = i3;
                i8 = i252;
                exploreViewModel5 = exploreViewModel4;
                mutableStateFlow4 = mutableStateFlow3;
                exploreCustomHeaderRow5 = exploreCustomHeaderRow4;
                context5 = context4;
                userEntity3 = userEntity2;
                list4 = products;
                i9 = 0;
                value3 = mutableStateFlow4.getValue();
                obj5 = coroutine_suspended;
                uIState3 = (ExploreViewModel.UIState) value3;
                i23 = i9;
                viewHolderState4 = ViewHolderState.READY;
                i24 = i5;
                items = exploreViewModel5.getItems(userEntity3.getPlatform(), list3, list2, list4);
                this.L$0 = exploreViewModel5;
                this.L$1 = context5;
                this.L$2 = exploreCustomHeaderRow5;
                this.L$3 = defaultRaise10;
                defaultRaise14 = defaultRaise10;
                this.L$4 = SpillingKt.nullOutSpilledVariable(raise3);
                this.L$5 = userEntity3;
                this.L$6 = list3;
                this.L$7 = list4;
                mutableStateFlow7 = mutableStateFlow4;
                this.L$8 = mutableStateFlow7;
                this.L$9 = value3;
                this.L$10 = uIState3;
                this.L$11 = list2;
                this.L$12 = viewHolderState4;
                this.L$13 = items;
                this.L$14 = null;
                this.I$0 = i6;
                this.I$1 = i7;
                this.I$2 = i8;
                this.I$3 = i24;
                this.I$4 = i23;
                this.I$5 = 0;
                this.label = 5;
                info = exploreViewModel5.getInfo(context5, this);
                list13 = list2;
                if (info == obj5) {
                }
                break;
            case 5:
                int i44 = this.I$5;
                int i45 = this.I$4;
                int i46 = this.I$3;
                int i47 = this.I$2;
                int i48 = this.I$1;
                int i49 = this.I$0;
                List list19 = (List) this.L$13;
                ViewHolderState viewHolderState5 = (ViewHolderState) this.L$12;
                List list20 = (List) this.L$11;
                ExploreViewModel.UIState uIState4 = (ExploreViewModel.UIState) this.L$10;
                Object obj6 = this.L$9;
                MutableStateFlow mutableStateFlow8 = (MutableStateFlow) this.L$8;
                List<ProductsEntity.Product> list21 = (List) this.L$7;
                List<AccountEntity> list22 = (List) this.L$6;
                UserEntity userEntity8 = (UserEntity) this.L$5;
                Raise raise5 = (Raise) this.L$4;
                DefaultRaise defaultRaise20 = (DefaultRaise) this.L$3;
                ExploreCustomHeaderRow exploreCustomHeaderRow12 = (ExploreCustomHeaderRow) this.L$2;
                Context context11 = (Context) this.L$1;
                ExploreViewModel exploreViewModel12 = (ExploreViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                i10 = i45;
                defaultRaise11 = defaultRaise20;
                i11 = i44;
                raise3 = raise5;
                i12 = i48;
                mutableStateFlow5 = mutableStateFlow8;
                exploreCustomHeaderRow5 = exploreCustomHeaderRow12;
                i13 = i46;
                obj2 = obj6;
                userEntity3 = userEntity8;
                obj3 = coroutine_suspended;
                viewHolderState = viewHolderState5;
                list3 = list22;
                exploreViewModel5 = exploreViewModel12;
                list5 = list20;
                i14 = i49;
                list6 = list21;
                context5 = context11;
                i15 = i47;
                uIState = uIState4;
                list7 = list19;
                list8 = (List) obj;
                this.L$0 = exploreViewModel5;
                this.L$1 = context5;
                this.L$2 = exploreCustomHeaderRow5;
                this.L$3 = defaultRaise11;
                defaultRaise12 = defaultRaise11;
                this.L$4 = SpillingKt.nullOutSpilledVariable(raise3);
                this.L$5 = userEntity3;
                this.L$6 = list3;
                this.L$7 = list6;
                this.L$8 = mutableStateFlow5;
                this.L$9 = obj2;
                this.L$10 = uIState;
                this.L$11 = list5;
                this.L$12 = viewHolderState;
                this.L$13 = list7;
                this.L$14 = list8;
                this.I$0 = i14;
                i16 = i12;
                this.I$1 = i16;
                viewHolderState2 = viewHolderState;
                int i262 = i15;
                this.I$2 = i262;
                i17 = i262;
                int i272 = i13;
                this.I$3 = i272;
                i18 = i272;
                i19 = i10;
                this.I$4 = i19;
                this.I$5 = i11;
                this.label = 6;
                productInterests = exploreViewModel5.getProductInterests(userEntity3, list3, list5, this);
                list9 = list5;
                obj4 = obj3;
                if (productInterests != obj4) {
                }
                break;
            case 6:
                int i50 = this.I$4;
                int i51 = this.I$3;
                int i52 = this.I$2;
                int i53 = this.I$1;
                int i54 = this.I$0;
                list8 = (List) this.L$14;
                List list23 = (List) this.L$13;
                viewHolderState3 = (ViewHolderState) this.L$12;
                List list24 = (List) this.L$11;
                ExploreViewModel.UIState uIState5 = (ExploreViewModel.UIState) this.L$10;
                Object obj7 = this.L$9;
                mutableStateFlow6 = (MutableStateFlow) this.L$8;
                List<ProductsEntity.Product> list25 = (List) this.L$7;
                List<AccountEntity> list26 = (List) this.L$6;
                i21 = i50;
                UserEntity userEntity9 = (UserEntity) this.L$5;
                Raise raise6 = (Raise) this.L$4;
                defaultRaise13 = (DefaultRaise) this.L$3;
                ExploreCustomHeaderRow exploreCustomHeaderRow13 = (ExploreCustomHeaderRow) this.L$2;
                Context context12 = (Context) this.L$1;
                ExploreViewModel exploreViewModel13 = (ExploreViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                exploreViewModel6 = exploreViewModel13;
                list12 = list25;
                userEntity4 = userEntity9;
                raise4 = raise6;
                context6 = context12;
                obj4 = coroutine_suspended;
                list10 = list26;
                i17 = i52;
                i22 = i54;
                list9 = list24;
                uIState2 = uIState5;
                exploreCustomHeaderRow6 = exploreCustomHeaderRow13;
                productInterests = obj;
                i18 = i51;
                obj2 = obj7;
                i20 = i53;
                list11 = list23;
                list14 = list8;
                list15 = (List) productInterests;
                faqs = exploreViewModel6.getFaqs();
                if (!mutableStateFlow6.compareAndSet(obj2, ExploreViewModel.UIState.copy$default(uIState2, null, exploreCustomHeaderRow6, list11, list14, list15, faqs, viewHolderState3, 1, null))) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
