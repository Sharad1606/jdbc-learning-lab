package com.sharad.service;

import java.util.List;

import com.sharad.dto.OwnerDTO;
import com.sharad.exception.DuplicateOwnerException;
import com.sharad.exception.OwnerNotFoundException;

/**
 * @author sharad1606
 *
 */
public interface OwnerService {
	void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerException;

	OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;

	void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException;

	void deleteOwner(int ownerId) throws OwnerNotFoundException;

	List<OwnerDTO> findAllOwners();
}