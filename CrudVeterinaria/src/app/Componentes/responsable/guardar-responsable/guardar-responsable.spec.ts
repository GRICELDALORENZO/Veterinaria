import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GuardarResponsable } from './guardar-responsable';

describe('GuardarResponsable', () => {
  let component: GuardarResponsable;
  let fixture: ComponentFixture<GuardarResponsable>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [GuardarResponsable]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GuardarResponsable);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
