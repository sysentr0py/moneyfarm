package com.moneyfarm.domain.interactor.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.interactor.UseCase;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FindXOProductPortfolioUseCase.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/interactor/portfolio/FindXOProductPortfolioUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/domain/entities/product/XOProductEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findPortfolioIdForXOProduct", "", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "product", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FindXOProductPortfolioUseCase implements UseCase<XOProductEntity, AccountEntity.PortfolioPreview> {
    private final UserDataSource userDataSource;

    public FindXOProductPortfolioUseCase(UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
    }

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(XOProductEntity xOProductEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends AccountEntity.PortfolioPreview>> continuation) {
        return execute2(xOProductEntity, (Continuation<? super Either<? extends MfErrorEntity, AccountEntity.PortfolioPreview>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute2(XOProductEntity xOProductEntity, Continuation<? super Either<? extends MfErrorEntity, AccountEntity.PortfolioPreview>> continuation) {
        FindXOProductPortfolioUseCase$execute$1 findXOProductPortfolioUseCase$execute$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        XOProductEntity xOProductEntity2;
        FindXOProductPortfolioUseCase findXOProductPortfolioUseCase;
        AccountEntity.PortfolioPreview findPortfolioIdForXOProduct;
        FindXOProductPortfolioUseCase findXOProductPortfolioUseCase2;
        XOProductEntity xOProductEntity3;
        Either right;
        Either either;
        if (continuation instanceof FindXOProductPortfolioUseCase$execute$1) {
            findXOProductPortfolioUseCase$execute$1 = (FindXOProductPortfolioUseCase$execute$1) continuation;
            if ((findXOProductPortfolioUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                findXOProductPortfolioUseCase$execute$1.label -= Integer.MIN_VALUE;
                obj = findXOProductPortfolioUseCase$execute$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = findXOProductPortfolioUseCase$execute$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    findXOProductPortfolioUseCase$execute$1.L$0 = xOProductEntity;
                    findXOProductPortfolioUseCase$execute$1.L$1 = this;
                    findXOProductPortfolioUseCase$execute$1.label = 1;
                    obj = userDataSource.cachedAccounts(findXOProductPortfolioUseCase$execute$1);
                    if (obj != coroutine_suspended) {
                        xOProductEntity2 = xOProductEntity;
                        findXOProductPortfolioUseCase = this;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = findXOProductPortfolioUseCase$execute$1.I$0;
                    findXOProductPortfolioUseCase2 = (FindXOProductPortfolioUseCase) findXOProductPortfolioUseCase$execute$1.L$1;
                    xOProductEntity3 = (XOProductEntity) findXOProductPortfolioUseCase$execute$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    either = (Either) obj;
                    if (!(either instanceof Either.Right)) {
                        return new Either.Right(findXOProductPortfolioUseCase2.findPortfolioIdForXOProduct((List) ((Either.Right) either).getValue(), xOProductEntity3));
                    }
                    if (either instanceof Either.Left) {
                        return either;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                findXOProductPortfolioUseCase = (FindXOProductPortfolioUseCase) findXOProductPortfolioUseCase$execute$1.L$1;
                xOProductEntity2 = (XOProductEntity) findXOProductPortfolioUseCase$execute$1.L$0;
                ResultKt.throwOnFailure(obj);
                findPortfolioIdForXOProduct = findXOProductPortfolioUseCase.findPortfolioIdForXOProduct((Collection) obj, xOProductEntity2);
                if (findPortfolioIdForXOProduct == null && (right = EitherKt.right(findPortfolioIdForXOProduct)) != null) {
                    return right;
                }
                this.userDataSource.clearUser();
                UserDataSource userDataSource2 = this.userDataSource;
                findXOProductPortfolioUseCase$execute$1.L$0 = xOProductEntity2;
                findXOProductPortfolioUseCase$execute$1.L$1 = this;
                findXOProductPortfolioUseCase$execute$1.I$0 = 0;
                findXOProductPortfolioUseCase$execute$1.label = 2;
                obj = userDataSource2.getAccounts(findXOProductPortfolioUseCase$execute$1);
                if (obj != coroutine_suspended) {
                    findXOProductPortfolioUseCase2 = this;
                    xOProductEntity3 = xOProductEntity2;
                    either = (Either) obj;
                    if (!(either instanceof Either.Right)) {
                    }
                }
                return coroutine_suspended;
            }
        }
        findXOProductPortfolioUseCase$execute$1 = new FindXOProductPortfolioUseCase$execute$1(this, continuation);
        obj = findXOProductPortfolioUseCase$execute$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = findXOProductPortfolioUseCase$execute$1.label;
        if (i != 0) {
        }
        findPortfolioIdForXOProduct = findXOProductPortfolioUseCase.findPortfolioIdForXOProduct((Collection) obj, xOProductEntity2);
        if (findPortfolioIdForXOProduct == null) {
        }
        this.userDataSource.clearUser();
        UserDataSource userDataSource22 = this.userDataSource;
        findXOProductPortfolioUseCase$execute$1.L$0 = xOProductEntity2;
        findXOProductPortfolioUseCase$execute$1.L$1 = this;
        findXOProductPortfolioUseCase$execute$1.I$0 = 0;
        findXOProductPortfolioUseCase$execute$1.label = 2;
        obj = userDataSource22.getAccounts(findXOProductPortfolioUseCase$execute$1);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    private final AccountEntity.PortfolioPreview findPortfolioIdForXOProduct(Collection<AccountEntity> collection, XOProductEntity xOProductEntity) {
        Object obj;
        List<AccountEntity.PortfolioPreview> portfolioPreviews;
        Iterator<T> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((AccountEntity) obj).getProduct().getId(), xOProductEntity.getValue().getKey())) {
                break;
            }
        }
        AccountEntity accountEntity = (AccountEntity) obj;
        if (accountEntity == null || (portfolioPreviews = accountEntity.getPortfolioPreviews()) == null) {
            return null;
        }
        return (AccountEntity.PortfolioPreview) CollectionsKt.firstOrNull((List) portfolioPreviews);
    }
}
